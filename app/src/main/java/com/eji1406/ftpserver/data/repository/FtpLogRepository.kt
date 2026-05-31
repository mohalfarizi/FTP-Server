package com.eji1406.ftpserver.data.repository

import android.util.Log
import com.eji1406.ftpserver.data.ClientTransferSpeed
import com.eji1406.ftpserver.data.FtpClient
import com.eji1406.ftpserver.data.FtpDatabase
import com.eji1406.ftpserver.data.FtpLogEvent
import com.eji1406.ftpserver.data.FtpLogType
import com.eji1406.ftpserver.data.FtpServerManager
import com.eji1406.ftpserver.data.SessionInfo
import com.eji1406.ftpserver.data.utils.toMbPerSec
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

abstract class FtpLogRepository {
    abstract val clients: StateFlow<List<FtpClient>>
}

class RealFtpLogRepository(val database: FtpDatabase, val manager: FtpServerManager): FtpLogRepository() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private val _clients = MutableStateFlow<List<FtpClient>>(emptyList())
    override val clients: StateFlow<List<FtpClient>> = _clients.asStateFlow()

    init {
        scope.launch { manager.sessionIds.collect { updateClients(it) } }
        scope.launch { manager.logFlow.collect { insertLog(it) } }
        scope.launch { manager.transferSpeed.collect { speed -> speed.perClient.forEach { insertStream(it) } } }
    }

    private suspend fun insertLog(event: FtpLogEvent) {
        if (event.clientIp != null) {
            clients.value.find { it.id == event.clientIp }?.let { client ->
                when(event.type) {
                    FtpLogType.SESSION -> if (event.isBegin == true) client.notifyConnected() else client.notifyDisconnected()
                    FtpLogType.AUTH -> client.notifyAuth(event.isBegin == true)
                    FtpLogType.UPLOAD -> {
                        if (event.isBegin == true) client.notifyTransferStart(FtpLogType.UPLOAD, event.fileName ?: "")
                        else if (event.isBegin == false) client.notifyTransferEnd()
                    }
                    FtpLogType.DOWNLOAD -> {
                        if (event.isBegin == true) client.notifyTransferStart(FtpLogType.DOWNLOAD, event.fileName ?: "")
                        else if (event.isBegin == false) client.notifyTransferEnd()
                    }
                    FtpLogType.APPEND -> {
                        if (event.isBegin == true) client.notifyTransferStart(FtpLogType.APPEND, event.fileName ?: "")
                        else if (event.isBegin == false) client.notifyTransferEnd()
                    }
                    FtpLogType.DELETE -> {
                        if (event.isBegin == true) client.notifyTransferStart(FtpLogType.DELETE, event.fileName ?: "")
                        else if (event.isBegin == false) client.notifyTransferEnd()
                    }
                    FtpLogType.RENAME -> client.notifyActivity(FtpLogType.RENAME, event.fileName)
                    FtpLogType.MOVE -> client.notifyActivity(FtpLogType.MOVE, event.fileName)
                    FtpLogType.MKDIR -> client.notifyActivity(FtpLogType.MKDIR, event.fileName)
                    FtpLogType.RMDIR -> client.notifyActivity(FtpLogType.RMDIR, event.fileName)
                    FtpLogType.CHANGE_DIR -> client.updateCurrentPath(event.fileName ?: "")
                    FtpLogType.ERROR -> {}
                }
            }
        }
//        database.logDao().insert(event)
    }

    private fun insertStream(stream: ClientTransferSpeed) {
        clients.value.find { it.id == stream.clientId }?.let { client ->
            Log.d("transferSpeed", "${stream.uploadBytesPerSec} ${stream.downloadBytesPerSec}")
            client.transferSpeed.value = stream.uploadBytesPerSec.toMbPerSec() to stream.downloadBytesPerSec.toMbPerSec()
        }
    }

    private fun updateClients(ids: Set<SessionInfo>) {
        Log.d("updateClients", ids.toString())
        _clients.value = _clients.value.filter { ids.find { id -> id.id == it.id } != null }
        ids.forEach { id ->
            val client = _clients.value.find { it.id == id.id }
            if (client == null) _clients.value = buildList {
                add(FtpClient(id.id, id.ip))
                addAll(_clients.value)
            }
        }
    }

    suspend fun deleteAllLogs() {
        database.logDao().deleteBefore(System.currentTimeMillis())
    }

    fun release() {
        manager.release()
        scope.cancel()
    }
}