package com.eji1406.ftpserver

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.eji14.cattycat.navigation.PageNavigation
import com.eji1406.ftpserver.basic.Pages
import com.eji1406.ftpserver.data.FtpDatabase
import com.eji1406.ftpserver.data.FtpServerManager
import com.eji1406.ftpserver.data.config.FtpServerConfigRepositoryImpl
import com.eji1406.ftpserver.data.repository.RealFtpLogRepository
import com.eji1406.ftpserver.ui.utils.PermissionHelper

class MainViewModel(
    context: Context,
    val configRepository: FtpServerConfigRepositoryImpl,
    database: FtpDatabase
) : ViewModel() {
    val logRepository = RealFtpLogRepository(database, FtpServerManager())
    val nav = PageNavigation<Pages>(Pages.Home)

    val manager = logRepository.manager

    var showRequirementDialog by mutableStateOf(false)
    var isStorageGranted by mutableStateOf(false)
    var isNotificationGranted by mutableStateOf(false)
    var isStoragePermPermanentlyDenied by mutableStateOf(false)
    var isNotificationPermPermanentlyDenied by mutableStateOf(false)

    init {
        isStorageGranted = PermissionHelper.hasStoragePermission(context)
        isNotificationGranted = PermissionHelper.hasNotificationPermission(context)
        showRequirementDialog = !isStorageGranted || !isNotificationGranted
    }

    fun closeRequirementDialog() {
        if (isStorageGranted && isNotificationGranted) showRequirementDialog = false
    }

    override fun onCleared() {
        super.onCleared()
        logRepository.release()
    }
}