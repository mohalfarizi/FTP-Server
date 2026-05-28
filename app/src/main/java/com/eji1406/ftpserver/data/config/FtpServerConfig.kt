package com.eji1406.ftpserver.data.config

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

object FtpConfigKeys {
    val PORT = intPreferencesKey("port")
    val USERNAME = stringPreferencesKey("username")
    val PASSWORD = stringPreferencesKey("password")
    val IS_ANONYMOUS = booleanPreferencesKey("is_anonymous")
    val IS_READ_ONLY = booleanPreferencesKey("is_read_only")
    val SHARED_DIRECTORY_PATH = stringPreferencesKey("shared_directory_path")
    val AUTO_START_ON_WIFI_CONNECT = booleanPreferencesKey("auto_start_on_wifi_connect")
}

data class FtpServerConfig(
    val port: Int = 2121,
    val username: String = "user",
    val password: String = "1234",
    val isAnonymous: Boolean = false,
    val isReadOnly: Boolean = false,
    val sharedDirectoryPath: String = "/storage/emulated/0",
    val autoStartOnWifiConnect: Boolean = false,
)

fun Preferences.toFtpServerConfig() = FtpServerConfig(
    port = this[FtpConfigKeys.PORT] ?: 2121,
    username = this[FtpConfigKeys.USERNAME] ?: "user",
    password = this[FtpConfigKeys.PASSWORD] ?: "",
    isAnonymous = this[FtpConfigKeys.IS_ANONYMOUS] ?: false,
    isReadOnly = this[FtpConfigKeys.IS_READ_ONLY] ?: false,
    sharedDirectoryPath = this[FtpConfigKeys.SHARED_DIRECTORY_PATH] ?: "/storage/emulated/0",
    autoStartOnWifiConnect = this[FtpConfigKeys.AUTO_START_ON_WIFI_CONNECT] ?: false,
)

val Context.ftpDataStore by preferencesDataStore(name = "ftp_server_config")