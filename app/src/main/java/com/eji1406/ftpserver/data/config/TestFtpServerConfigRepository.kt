package com.eji1406.ftpserver.data.config

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class TestFtpServerConfigRepository(
    initialConfig: FtpServerConfig = FtpServerConfig(isReadOnly = true, autoStartOnWifiConnect = true, isAnonymous = false)
) : FtpServerConfigRepositoryImpl() {

    private val _config = MutableStateFlow(initialConfig)
    override val config: Flow<FtpServerConfig> = _config

    override suspend fun save(config: FtpServerConfig) {
        _config.value = config
    }
}