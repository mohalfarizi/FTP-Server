package com.eji1406.ftpserver.data

import com.eji1406.ftpserver.data.config.FtpServerConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// TestFtpServerManager.kt
class TestFtpServerManager(
    initialState: FtpServerState = FtpServerState.Stopped,
//    initialState: FtpServerState = FtpServerState.Running("192.168.0.116", 1234),
) : FtpServerManagerBase() {

    private val _state = MutableStateFlow(initialState)
    override val state: StateFlow<FtpServerState> = _state.asStateFlow()

    private val _transferSpeed = MutableStateFlow(TransferSpeed(1000L, 1000L))
    override val transferSpeed: StateFlow<TransferSpeed> = _transferSpeed.asStateFlow()

    override fun start(config: FtpServerConfig) {
        _state.value = FtpServerState.Running(
            ip = "192.168.1.100",
            port = config.port,
        )
    }

    override fun stop() {
        _state.value = FtpServerState.Stopped
    }
}