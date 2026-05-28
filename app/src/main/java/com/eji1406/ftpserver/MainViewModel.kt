package com.eji1406.ftpserver

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.eji14.cattycat.navigation.PageNavigation
import com.eji1406.ftpserver.basic.Pages
import com.eji1406.ftpserver.data.FtpServerManager
import com.eji1406.ftpserver.data.config.FtpServerConfigRepositoryImpl
import com.eji1406.ftpserver.data.repository.FtpLogRepository
import com.eji1406.ftpserver.ui.utils.PermissionHelper
import kotlinx.coroutines.launch

class MainViewModel(
    context: Context,
    val configRepository: FtpServerConfigRepositoryImpl,
    val logRepository: FtpLogRepository
) : ViewModel() {
    val nav = PageNavigation<Pages>(Pages.Home)
    val manager = FtpServerManager()

    var showRequirementDialog by mutableStateOf(false)
    var isStorageGranted by mutableStateOf(false)
    var isNotificationGranted by mutableStateOf(false)
    var isStoragePermPermanentlyDenied by mutableStateOf(false)
    var isNotificationPermPermanentlyDenied by mutableStateOf(false)

    init {
        isStorageGranted = PermissionHelper.hasStoragePermission(context)
        isNotificationGranted = PermissionHelper.hasNotificationPermission(context)
        showRequirementDialog = !isStorageGranted || !isNotificationGranted

        viewModelScope.launch {
            manager.logFlow.collect { event ->
                logRepository.insertLog(event)

            }
        }
    }

    fun closeRequirementDialog() {
        if (isStorageGranted && isNotificationGranted) showRequirementDialog = false
    }

    override fun onCleared() {
        viewModelScope.launch { logRepository.deleteAllLogs() }
        super.onCleared()
        manager.release()
    }
}