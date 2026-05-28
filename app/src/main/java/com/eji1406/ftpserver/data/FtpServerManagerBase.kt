package com.eji1406.ftpserver.data

import com.eji1406.ftpserver.data.config.FtpServerConfig
import kotlinx.coroutines.flow.StateFlow

// FtpServerManagerBase.kt
abstract class FtpServerManagerBase {
    abstract val state: StateFlow<FtpServerState>
    abstract val transferSpeed: StateFlow<TransferSpeed>
    val isRunning: Boolean get() = state.value is FtpServerState.Running
    abstract fun start(config: FtpServerConfig)
    abstract fun stop()
    open fun release() = stop()
}