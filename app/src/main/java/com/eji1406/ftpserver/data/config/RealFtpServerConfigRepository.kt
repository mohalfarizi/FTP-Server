package com.eji1406.ftpserver.data.config

import android.content.Context
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RealFtpServerConfigRepository(private val context: Context) : FtpServerConfigRepositoryImpl() {

    override val config: Flow<FtpServerConfig> = context.ftpDataStore.data
        .map { it.toFtpServerConfig() }

    override suspend fun save(config: FtpServerConfig) {
        context.ftpDataStore.edit { prefs ->
            prefs[FtpConfigKeys.PORT] = config.port
            prefs[FtpConfigKeys.USERNAME] = config.username
            prefs[FtpConfigKeys.PASSWORD] = config.password
            prefs[FtpConfigKeys.IS_ANONYMOUS] = config.isAnonymous
            prefs[FtpConfigKeys.IS_READ_ONLY] = config.isReadOnly
            prefs[FtpConfigKeys.SHARED_DIRECTORY_PATH] = config.sharedDirectoryPath
            prefs[FtpConfigKeys.AUTO_START_ON_WIFI_CONNECT] = config.autoStartOnWifiConnect
        }
    }
}