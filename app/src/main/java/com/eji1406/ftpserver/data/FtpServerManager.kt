package com.eji1406.ftpserver.data

import android.util.Log
import com.eji1406.ftpserver.data.config.FtpServerConfig
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import org.apache.ftpserver.FtpServerFactory
import org.apache.ftpserver.ftplet.Authority
import org.apache.ftpserver.ftplet.DefaultFtplet
import org.apache.ftpserver.ftplet.FtpException
import org.apache.ftpserver.ftplet.FtpReply
import org.apache.ftpserver.ftplet.FtpRequest
import org.apache.ftpserver.ftplet.FtpSession
import org.apache.ftpserver.ftplet.FtpletResult
import org.apache.ftpserver.listener.ListenerFactory
import org.apache.ftpserver.usermanager.PropertiesUserManagerFactory
import org.apache.ftpserver.usermanager.impl.BaseUser
import org.apache.ftpserver.usermanager.impl.ConcurrentLoginPermission
import org.apache.ftpserver.usermanager.impl.TransferRatePermission
import org.apache.ftpserver.usermanager.impl.WritePermission
import org.apache.mina.core.session.IoSession
import java.io.File
import java.net.BindException
import java.net.InetAddress
import java.net.NetworkInterface
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

@Suppress("SpellCheckingInspection")
class FtpServerManager : FtpServerManagerBase() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    val logFlow = MutableSharedFlow<FtpLogEvent>(extraBufferCapacity = 64)

    private val _state = MutableStateFlow<FtpServerState>(FtpServerState.Stopped)
    override val state: StateFlow<FtpServerState> = _state.asStateFlow()

    private val _transferSpeed = MutableStateFlow(TransferSpeed(0L, 0L))
    override val transferSpeed: StateFlow<TransferSpeed> = _transferSpeed.asStateFlow()

    private var server: org.apache.ftpserver.FtpServer? = null
    private var speedPollingJob: Job? = null

    // Active sessions tracked by client IP: ip -> IoSession
    private val activeSessions = ConcurrentHashMap<String, IoSession>()

    // Byte snapshots from the previous polling tick, for delta calculation
    private val prevReadBytes = ConcurrentHashMap<String, Long>()
    private val prevWrittenBytes = ConcurrentHashMap<String, Long>()

    override fun start(config: FtpServerConfig) {
        if (isRunning) stop()
        _state.value = FtpServerState.Starting

        scope.launch {
            try {
                val ip = getWifiIpAddress()
                    ?: return@launch applyError(
                        reason = "Wi-Fi is not connected",
                        type = FtpServerState.Error.ErrorType.WIFI_UNAVAILABLE,
                    )

                if (config.port !in 1..65535) {
                    return@launch applyError(
                        reason = "Port ${config.port} is out of valid range",
                        type = FtpServerState.Error.ErrorType.INVALID_PORT,
                    )
                }

                val serverFactory = FtpServerFactory()

                val listenerFactory = ListenerFactory().apply {
                    port = config.port
                }
                serverFactory.addListener("default", listenerFactory.createListener())

                val userManagerFactory = PropertiesUserManagerFactory()
                val userManager = userManagerFactory.createUserManager()
                userManager.save(buildUser(config))
                serverFactory.userManager = userManager

                serverFactory.ftplets = linkedMapOf(
                    "speedTracker" to SpeedTrackerFtplet(activeSessions, logFlow)
                )

                val ftpServer = serverFactory.createServer()
                ftpServer.start()
                server = ftpServer

                _state.value = FtpServerState.Running(ip = ip, port = config.port)
                startSpeedPolling()
            } catch (e: FtpException) {
                val isBind = e.cause is BindException
                applyError(
                    reason = e.message ?: "Unknown FTP error",
                    type = if (isBind) FtpServerState.Error.ErrorType.PORT_IN_USE
                    else FtpServerState.Error.ErrorType.UNKNOWN,
                )
            } catch (e: Exception) {
                applyError(
                    reason = e.message ?: "Unexpected error",
                    type = FtpServerState.Error.ErrorType.UNKNOWN,
                )
            }
        }
    }

    override fun stop() {
        speedPollingJob?.cancel()
        speedPollingJob = null
        server?.stop()
        server = null
        activeSessions.clear()
        prevReadBytes.clear()
        prevWrittenBytes.clear()
        _transferSpeed.value = TransferSpeed(0L, 0L)
        _state.value = FtpServerState.Stopped
    }

    override fun release() {
        stop()
        scope.cancel()
    }

    // region Internals

    private fun buildUser(config: FtpServerConfig): BaseUser {
        val authorities = mutableListOf<Authority>().apply {
            if (!config.isReadOnly) add(WritePermission())
            add(ConcurrentLoginPermission(10, 5))
            add(TransferRatePermission(0, 0))
        }
        return BaseUser().apply {
            if (config.isAnonymous) {
                name = "anonymous"
                password = ""
            } else {
                name = config.username
                password = config.password
            }
            homeDirectory = config.sharedDirectoryPath
            enabled = true
            setAuthorities(authorities)
        }
    }

    private fun startSpeedPolling() {
        speedPollingJob = scope.launch {
            while (isActive && isRunning) {
                delay(SPEED_POLL_INTERVAL_MS)

                val perClient = mutableListOf<ClientTransferSpeed>()
                var totalUp = 0L
                var totalDown = 0L

                for ((ip, ioSession) in activeSessions) {
                    val currentRead = ioSession.readBytes
                    val currentWritten = ioSession.writtenBytes

                    val prevRead = prevReadBytes[ip] ?: currentRead
                    val prevWritten = prevWrittenBytes[ip] ?: currentWritten

                    val upPerSec = (currentRead - prevRead) * 1000L / SPEED_POLL_INTERVAL_MS
                    val downPerSec = (currentWritten - prevWritten) * 1000L / SPEED_POLL_INTERVAL_MS

                    Log.d("FtpServerManager", "ip: $ip, upPerSec: $upPerSec, downPerSec: $downPerSec")

                    prevReadBytes[ip] = currentRead
                    prevWrittenBytes[ip] = currentWritten

                    totalUp += upPerSec.coerceAtLeast(0L)
                    totalDown += downPerSec.coerceAtLeast(0L)

                    perClient += ClientTransferSpeed(
                        clientIp = ip,
                        uploadBytesPerSec = upPerSec.coerceAtLeast(0L),
                        downloadBytesPerSec = downPerSec.coerceAtLeast(0L),
                    )
                }

                _transferSpeed.value = TransferSpeed(
                    uploadBytesPerSec = totalUp,
                    downloadBytesPerSec = totalDown,
                    perClient = perClient,
                )
            }
        }
    }

    private fun applyError(reason: String, type: FtpServerState.Error.ErrorType) {
        server?.stop()
        server = null
        _state.value = FtpServerState.Error(reason = reason, type = type)
    }

    private fun getWifiIpAddress(): String? {
        return NetworkInterface.getNetworkInterfaces()
            ?.toList()
            ?.flatMap { it.inetAddresses.toList() }
            ?.firstOrNull { addr ->
                !addr.isLoopbackAddress &&
                        addr is InetAddress &&
                        addr.hostAddress?.contains(':') == false
            }
            ?.hostAddress
    }

    // endregion

    private class SpeedTrackerFtplet(
        private val activeSessions: ConcurrentHashMap<String, IoSession>,
        private val logFlow: MutableSharedFlow<FtpLogEvent>
    ) : DefaultFtplet() {

        private val pendingRenames = ConcurrentHashMap<UUID, String>()

        override fun onConnect(session: FtpSession): FtpletResult {
            val ip = clientIp(session) ?: return FtpletResult.DEFAULT
            val ioSession = ioSessionFrom(session) ?: return FtpletResult.DEFAULT
            activeSessions[ip] = ioSession
            log(FtpLogType.SESSION, "connect", ip, true)
            return FtpletResult.DEFAULT
        }

        override fun onDisconnect(session: FtpSession): FtpletResult {
            val ip = clientIp(session) ?: return FtpletResult.DEFAULT
            activeSessions.remove(ip)
            pendingRenames.remove(session.sessionId)
            log(FtpLogType.SESSION, "disconnect", ip, false)
            return FtpletResult.DEFAULT
        }

        override fun beforeCommand(session: FtpSession, request: FtpRequest): FtpletResult {
            val ip = clientIp(session)
            when (request.command) {
                "STOR", "STOU" -> log(FtpLogType.UPLOAD,   "upload",   ip, true,  request.argument)
                "RETR"         -> log(FtpLogType.DOWNLOAD,  "download", ip, true,  request.argument)
                "APPE"         -> log(FtpLogType.APPEND,    "append",   ip, true,  request.argument)
                "MKD"          -> log(FtpLogType.MKDIR,     "mkdir",    ip, true,  request.argument)
                "RMD"          -> log(FtpLogType.RMDIR,     "rmdir",    ip, true,  request.argument)
                "DELE"         -> log(FtpLogType.DELETE,    "delete",   ip, true,  request.argument)
                "RNFR"         -> pendingRenames[session.sessionId] = request.argument ?: return FtpletResult.DEFAULT
            }
            return FtpletResult.DEFAULT
        }

        override fun afterCommand(session: FtpSession, request: FtpRequest, reply: FtpReply): FtpletResult {
            val ip = clientIp(session)
            when (request.command) {
                "STOR", "STOU" -> log(FtpLogType.UPLOAD,   "upload",   ip, false, request.argument)
                "RETR"         -> log(FtpLogType.DOWNLOAD,  "download", ip, false, request.argument)
                "APPE"         -> log(FtpLogType.APPEND,    "append",   ip, false, request.argument)
                "MKD"          -> log(FtpLogType.MKDIR,     "mkdir",    ip, false, request.argument)
                "RMD"          -> log(FtpLogType.RMDIR,     "rmdir",    ip, false, request.argument)
                "DELE"         -> log(FtpLogType.DELETE,    "delete",   ip, false, request.argument)
                "PASS" -> when (reply.code) {
                    230 -> log(FtpLogType.AUTH, "success", ip, false)
                    530 -> log(FtpLogType.AUTH, "fail",    ip, false)
                }
                "RNTO" -> {
                    val oldPath = pendingRenames.remove(session.sessionId)
                        ?: return FtpletResult.DEFAULT
                    val newPath = request.argument
                        ?: return FtpletResult.DEFAULT

                    val isMove = File(oldPath).parent != File(newPath).parent
                    if (isMove) {
                        log(FtpLogType.MOVE, "move", ip, true,  oldPath)
                        log(FtpLogType.MOVE, "move", ip, false, newPath)
                    } else {
                        log(FtpLogType.RENAME, "rename", ip, true,  oldPath)
                        log(FtpLogType.RENAME, "rename", ip, false, newPath)
                    }
                }
            }
            return FtpletResult.DEFAULT
        }

        private fun clientIp(session: FtpSession): String? =
            session.clientAddress?.address?.hostAddress

        private fun ioSessionFrom(session: FtpSession): IoSession? = runCatching {
            val field = session.javaClass.getDeclaredField("ioSession")
            field.isAccessible = true
            field.get(session) as? IoSession
        }.getOrNull()

        private fun log(
            type: FtpLogType,
            message: String,
            clientIp: String? = null,
            isBegin: Boolean? = null,
            fileName: String? = null
        ) { logFlow.tryEmit(FtpLogEvent(type, message, clientIp, isBegin, fileName)) }
    }

    companion object {
        private const val SPEED_POLL_INTERVAL_MS = 1_000L
    }
}