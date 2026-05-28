package com.eji1406.ftpserver.ui.screen.setting

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.eji14.cattycat.ui.screen.ScreenHolder
import com.eji1406.ftpserver.data.config.FtpServerConfig
import com.eji1406.ftpserver.data.config.FtpServerConfigRepositoryImpl
import kotlinx.coroutines.flow.first

class SettingHolder(val configRepo: FtpServerConfigRepositoryImpl) : ScreenHolder("Settings", saveScrollState = false) {
    var port by mutableStateOf("")
    var portError by mutableStateOf<String?>(null)
    var username by mutableStateOf("")
    var usernameError by mutableStateOf<String?>(null)
    var password by mutableStateOf("")
    var passwordError by mutableStateOf<String?>(null)
    var isPasswordVisible by mutableStateOf(false)

    var anonymous by mutableStateOf(false)
    var readOnly by mutableStateOf(false)
    var sharedDirectoryPath by mutableStateOf("/")
    var autoConnectWifi by mutableStateOf(false)

    var hasErrors by mutableStateOf(false)
    var hasUnsavedChanges by mutableStateOf(false)
    var showResetConfirmDialog by mutableStateOf(false)

    private fun getLocalConfig(): FtpServerConfig {
        return FtpServerConfig(
            port.toIntOrNull() ?: 2121,
            username,
            password,
            anonymous,
            readOnly,
            sharedDirectoryPath,
            autoConnectWifi
        )
    }

    private fun notifyChanges() {
        if (!hasUnsavedChanges) hasUnsavedChanges = true
    }

    private fun checkErrors() {
        portError = when {
            port.isEmpty() -> "Port is required"
            port.toIntOrNull() == null -> "Port must be a number"
            port.toInt() !in 1024..65535 -> "Port must be in range 1024..65535"
            else -> null
        }
        if (!anonymous) {
            usernameError = when {
                username.isEmpty() -> "Username is required"
                else -> null
            }
            passwordError = when {
                password.isEmpty() -> "Password is required"
                else -> null
            }
        } else {
            usernameError = null
            passwordError = null
        }
        hasErrors = portError != null || usernameError != null || passwordError != null
    }

    override suspend fun onStart() {
        val config = configRepo.config.first()
        port = config.port.toString()
        username = config.username
        password = config.password
        anonymous = config.isAnonymous
        readOnly = config.isReadOnly
        sharedDirectoryPath = config.sharedDirectoryPath
        autoConnectWifi = config.autoStartOnWifiConnect
    }

    fun updatePort(newPort: String) {
        port = newPort
        if (portError != null) portError = null
        notifyChanges()
    }

    fun updateUsername(newUsername: String) {
        username = newUsername
        if (usernameError != null) usernameError = null
        notifyChanges()
    }

    fun updatePassword(newPassword: String) {
        password = newPassword
        if (passwordError != null) passwordError = null
        notifyChanges()
    }

    fun toggleAnonymous(change: Boolean) {
        anonymous = change
        notifyChanges()
    }

    fun toggleReadOnly(change: Boolean) {
        readOnly = change
        notifyChanges()
    }

    fun updatePath(newPath: String) {
        sharedDirectoryPath = newPath
        notifyChanges()
    }

    fun toggleAutoConnectWifi(change: Boolean) {
        autoConnectWifi = change
        notifyChanges()
    }

    fun resetSettings() {
        launch("save") {
            configRepo.save(FtpServerConfig())
            showResetConfirmDialog = false
            onStart()
        }
    }

    fun beforeNavBack(back: () -> Unit) {
        launch("navBack") {
            checkErrors()
            if (hasErrors) return@launch
            val local = getLocalConfig()
            val remote = configRepo.config.first()
            if (local != remote) configRepo.save(local)
            back()
        }
    }
}