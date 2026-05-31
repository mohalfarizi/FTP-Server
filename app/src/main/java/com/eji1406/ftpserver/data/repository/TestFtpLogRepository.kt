package com.eji1406.ftpserver.data.repository

import com.eji1406.ftpserver.data.FtpClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TestFtpLogRepository : FtpLogRepository() {
    private val _clients = MutableStateFlow<List<FtpClient>>(listOf(
        FtpClient(
            id = 1,
            address = "192.168.0.116"
        )
    ))
    override val clients: StateFlow<List<FtpClient>> = _clients.asStateFlow()
}