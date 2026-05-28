package com.eji1406.ftpserver.data.config

import kotlinx.coroutines.flow.Flow

abstract class FtpServerConfigRepositoryImpl {
    abstract val config: Flow<FtpServerConfig>
    abstract suspend fun save(config: FtpServerConfig)
}