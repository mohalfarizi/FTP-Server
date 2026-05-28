package com.eji1406.ftpserver.ui.screen.home

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.eji14.cattycat.ui.screen.ScreenHolder
import com.eji1406.ftpserver.data.FtpServerManagerBase
import com.eji1406.ftpserver.data.FtpServerState
import com.eji1406.ftpserver.data.config.FtpServerConfig
import com.eji1406.ftpserver.data.config.FtpServerConfigRepositoryImpl
import com.eji1406.ftpserver.data.utils.toMbPerSec
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class HomeHolder(private val manager: FtpServerManagerBase, configRepo: FtpServerConfigRepositoryImpl) : ScreenHolder("Home") {
    val serverConfig = configRepo.config.asStateFlow(FtpServerConfig())
    val serverState = manager.state
    val serverSpeed = manager.transferSpeed

    val uploadSpeed = serverSpeed.map { it.uploadBytesPerSec.toMbPerSec() }.asStateFlow("0")
    val downloadSpeed = serverSpeed.map { it.downloadBytesPerSec.toMbPerSec() }.asStateFlow("0")
    val clientCount = serverSpeed.map { it.perClient.size.toString() }.asStateFlow("0")

    val runningTime = MutableStateFlow("00:00:00")
    var errorReason by mutableStateOf<String?>(null)

    var showDialogServerInfo by mutableStateOf(false)

    private fun convertRunningTime(time: Int): String {
        val hours = time / 3600
        val minutes = (time % 3600) / 60
        val seconds = time % 60
        return "%02d:%02d:%02d".format(hours, minutes, seconds)
    }

    fun startServer() {
        errorReason = null
        launch("startServer", onStart = { Log.d("HomeHolder", "startServer") }, onEnd = { Log.d("HomeHolder", "endServer") }) {
            manager.start(serverConfig.first())
            serverState.collect { state ->
                Log.d("HomeHolder", "Server state: $state")
                val startTime = System.currentTimeMillis()
                while (state is FtpServerState.Running) {
                    val time = ((System.currentTimeMillis() - startTime) / 1000).toInt()
                    runningTime.value = convertRunningTime(time)
                    delay(100)
                }

                if (state is FtpServerState.Error) {
                    errorReason = state.reason
                    cancel("startServer")
                    return@collect
                }
            }
        }
    }

    fun stopServer() {
        manager.stop()
        cancel("startServer")
    }
}