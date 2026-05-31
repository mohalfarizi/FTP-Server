package com.eji1406.ftpserver

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.eji14.cattycat.navigation.NavigationHost
import com.eji1406.ftpserver.basic.Pages
import com.eji1406.ftpserver.ui.components.ButtonSimple
import com.eji1406.ftpserver.ui.config.LocalUIConfig
import com.eji1406.ftpserver.ui.config.UIConfig
import com.eji1406.ftpserver.ui.icons.AppIcons
import com.eji1406.ftpserver.ui.icons.CheckSmall
import com.eji1406.ftpserver.ui.icons.Folder
import com.eji1406.ftpserver.ui.icons.Notification
import com.eji1406.ftpserver.ui.icons.Verified
import com.eji1406.ftpserver.ui.screen.home.HomeHolder
import com.eji1406.ftpserver.ui.screen.home.HomeScreen
import com.eji1406.ftpserver.ui.screen.setting.SettingHolder
import com.eji1406.ftpserver.ui.screen.setting.SettingScreen
import com.eji1406.ftpserver.ui.theme.FTPServerTheme
import com.eji1406.ftpserver.ui.utils.PermissionHelper
import androidx.core.net.toUri
import com.eji1406.ftpserver.ui.screen.logs.LogsHolder
import com.eji1406.ftpserver.ui.screen.logs.LogsScreen
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {

    val model by viewModel<MainViewModel>()

    val storagePermissionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) {
        if (PermissionHelper.hasStoragePermission(this@MainActivity)) {
            model.isStorageGranted = true
        }
    }

    val legacyStoragePermissionsLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val allGranted = permissions.values.all { it }
        if (allGranted) {
            model.isStorageGranted = true
        } else {
            val permanentlyDenied = PermissionHelper.getLegacyStoragePermissions().any {
                !shouldShowRequestPermissionRationale(it)
            }
            model.isStoragePermPermanentlyDenied = permanentlyDenied
        }
    }

    private val notificationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            model.isNotificationGranted = true
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val permanentlyDenied = !shouldShowRequestPermissionRationale(Manifest.permission.POST_NOTIFICATIONS)
            model.isNotificationPermPermanentlyDenied = permanentlyDenied
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val nav = model.nav
            FTPServerTheme {
                with(LocalUIConfig.current) {
                    DialogRequirements(
                        model,
                        ::requestStoragePermission,
                        ::requestNotificationPermission,
                        ::openAppSettings
                    )

                    NavigationHost(nav) { page ->
                        when (page) {
                            is Pages.Home -> HomeScreen(
                                remember { nav.getHolder(page) { HomeHolder(model.manager, model.configRepository) } },
                                navToSetting = { nav.navigateTo(Pages.Setting) },
                                navToLog = { nav.navigateTo(Pages.Log) }
                            )
                            is Pages.Setting -> SettingScreen(remember { nav.getHolder(page) { SettingHolder(model.configRepository) } }, nav::back)
                            is Pages.Log -> LogsScreen(remember { nav.getHolder(page) { LogsHolder(repository = model.logRepository) } }, nav::back)
                        }
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        model.isStorageGranted = PermissionHelper.hasStoragePermission(this)
        model.isNotificationGranted = PermissionHelper.hasNotificationPermission(this)
        if (!model.showRequirementDialog) model.showRequirementDialog = !model.isStorageGranted || !model.isNotificationGranted

    }

    private fun requestStoragePermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val intent = Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION).apply {
                data = "package:$packageName".toUri()
            }
            storagePermissionLauncher.launch(intent)
        } else {
            legacyStoragePermissionsLauncher.launch(PermissionHelper.getLegacyStoragePermissions())
        }
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    private fun openAppSettings() {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = "package:$packageName".toUri()
        }
        startActivity(intent)
    }
}

@Composable
private fun UIConfig.DialogRequirements(
    model: MainViewModel,
    onRequestStorage: () -> Unit,
    onRequestNotification: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (model.showRequirementDialog) Dialog({}) {
        Column(
            modifier
                .fillMaxWidth()
                .background(cl.container, sh.container)
                .padding(0.dp, dm.containerPad),
            Arrangement.spacedBy(10.dp)
        ) {
            Column(
                Modifier.padding(dm.containerPad, 0.dp),
                Arrangement.spacedBy(10.dp)
            ) {
                Icon(AppIcons.Verified, null, Modifier
                    .background(cl.primaryContainer, sh.container)
                    .padding(10.dp)
                    .size(36.dp), cl.primary)
                Text("App Permissions", style = st.screenTitle)
                Text("FTP Server needs the following permissions to work correctly.", style = st.content)
            }

            HorizontalDivider(color = cl.divider)

            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(dm.containerPad, 10.dp),
                Arrangement.spacedBy(15.dp)
            ) {
                DialogRequirementsItem(
                    AppIcons.Folder,
                    "Storage",
                    "Read & write files on device",
                    model.isStorageGranted,
                    model.isStoragePermPermanentlyDenied,
                    onRequestStorage,
                    onOpenSettings
                )

                HorizontalDivider(color = cl.divider)

                DialogRequirementsItem(
                    AppIcons.Notification,
                    "Notifications",
                    "Show foreground service status",
                    model.isNotificationGranted,
                    model.isNotificationPermPermanentlyDenied,
                    onRequestNotification,
                    onOpenSettings
                )
            }

            HorizontalDivider(color = cl.divider)

            ButtonSimple(
                model::closeRequirementDialog,
                Modifier
                    .fillMaxWidth()
                    .padding(dm.containerPad, 0.dp),
                enabled = model.isStorageGranted && model.isNotificationGranted
            ) { Text("Done", style = st.button) }
        }
    }
}

@Composable
private fun UIConfig.DialogRequirementsItem(
    icon: ImageVector,
    title: String,
    desc: String,
    isChecked: Boolean,
    isPermanentlyDenied: Boolean,
    onClick: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier.fillMaxWidth(),
        Arrangement.spacedBy(10.dp),
        Alignment.CenterVertically
    ) {
        Icon(icon, null, Modifier
            .background(cl.background, sh.containerSmall)
            .padding(12.dp)
            .size(28.dp), cl.primary)

        Column(
            Modifier.weight(1f),
            Arrangement.spacedBy(2.dp)
        ) {
            Text(title, style = st.miniTitle)
            Text(desc, style = st.label)
        }

        if (isChecked) Icon(AppIcons.CheckSmall, null, Modifier
            .background(cl.primaryContainer, sh.circle), cl.onContainer)
        else if (isPermanentlyDenied) ButtonSimple(onOpenSettings) { Text("Open\nSettings", style = st.button) }
        else ButtonSimple(onClick) { Text("Grant", style = st.button) }
    }
}