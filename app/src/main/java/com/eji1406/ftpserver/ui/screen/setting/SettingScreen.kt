package com.eji1406.ftpserver.ui.screen.setting

import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.eji14.cattycat.ui.layout.BasicLayout
import com.eji1406.ftpserver.data.config.TestFtpServerConfigRepository
import com.eji1406.ftpserver.data.utils.toRealPath
import com.eji1406.ftpserver.ui.components.ButtonSimple
import com.eji1406.ftpserver.ui.components.ButtonSimpleOutlined
import com.eji1406.ftpserver.ui.components.ErrorIndicator
import com.eji1406.ftpserver.ui.components.OutlinedTextFieldSimple
import com.eji1406.ftpserver.ui.components.TopBarSimple
import com.eji1406.ftpserver.ui.config.LocalUIConfig
import com.eji1406.ftpserver.ui.config.UIConfig
import com.eji1406.ftpserver.ui.icons.AndroidWifi
import com.eji1406.ftpserver.ui.icons.AppIcons
import com.eji1406.ftpserver.ui.icons.Block
import com.eji1406.ftpserver.ui.icons.ChevronRight
import com.eji1406.ftpserver.ui.icons.Folder
import com.eji1406.ftpserver.ui.icons.Person
import com.eji1406.ftpserver.ui.icons.PersonOff
import com.eji1406.ftpserver.ui.icons.Port
import com.eji1406.ftpserver.ui.icons.Refresh
import com.eji1406.ftpserver.ui.icons.VisibilityOff
import com.eji1406.ftpserver.ui.theme.FTPServerTheme
import com.eji1406.ftpserver.ui.utils.dotMatrixBackground
import com.eji1406.ftpserver.ui.utils.warningCirclesBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UIConfig.SettingScreen(holder: SettingHolder, navBack: () -> Unit, modifier: Modifier = Modifier) {
    val scrollBehaviour = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()
    val dirPickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocumentTree()
    ) { uri ->
        uri?.let {
            val realPath = it.toRealPath()
            if (realPath != null) holder.updatePath(realPath)
        }
    }

    BackHandler { holder.beforeNavBack(navBack) }

    DialogResetConfirm(holder)

    BasicLayout(
        modifier = modifier.background(cl.background).dotMatrixBackground(this),
        holder = holder,
        background = Color.Unspecified,
        contentPadding = dm.layoutPad,
        contentArrangement = Arrangement.spacedBy(15.dp),
        scrollBehavior = scrollBehaviour,
        topBar = { modifier ->
            TopBarSimple(
                "Setting",
                modifier,
                { holder.beforeNavBack(navBack) },
                scrollBehaviour
            )
        }
    ) {
        Spacer(Modifier)

        SettingLayout("CONNECTION") {
            SettingItem(
                AppIcons.Port, "Port",
            ) { OutlinedTextFieldSimple(
                holder.port,
                holder::updatePort,
                textStyle = st.textField,
                placeholder = { Text("9999", style = st.textFieldPlaceHolder) }
            ) }

            holder.portError?.let { ErrorIndicator(it) }

            HorizontalDivider(color = cl.divider)

            Row(
                Modifier.fillMaxWidth().padding(20.dp, 0.dp),
                Arrangement.spacedBy(10.dp),
                Alignment.CenterVertically
            ) {
                Icon(if (holder.anonymous) AppIcons.Block else AppIcons.Person)
                Column(
                    Modifier.weight(1f),
                    Arrangement.spacedBy(5.dp)
                ) {
                    val decoration = if (holder.anonymous) TextDecoration.LineThrough else null
                    Text("Username", style = st.miniTitle, textDecoration = decoration)
                    OutlinedTextFieldSimple(
                        if (holder.anonymous) "" else holder.username,
                        holder::updateUsername,
                        Modifier.fillMaxWidth(),
                        !holder.anonymous,
                        placeholder = { Text(if (holder.anonymous) "<anonymous>" else "", style = st.textFieldPlaceHolder) }
                    )
                    holder.usernameError?.let { ErrorIndicator(it) }

                    Text("Password", style = st.miniTitle, textDecoration = decoration)
                    OutlinedTextFieldSimple(
                        if (holder.anonymous) "" else holder.password,
                        holder::updatePassword,
                        Modifier.fillMaxWidth(),
                        !holder.anonymous,
                        visualTransformation = ot.textFieldPasswordVisual(holder.isPasswordVisible),
                        placeholder = { Text(if (holder.anonymous) "<anonymous>" else "******", style = st.textFieldPlaceHolder) },
                        trailingIcon = {
                            IconButton(
                                onClick = { holder.isPasswordVisible = !holder.isPasswordVisible },
                                Modifier.size(40.dp),
                                enabled = !holder.anonymous
                            ) { Icon(AppIcons.VisibilityOff, null) }
                        }
                    )
                    holder.passwordError?.let { ErrorIndicator(it) }
                }
            }
        }

        SettingLayout("ACCESS") {
            SettingItem(
                AppIcons.PersonOff,
                "Anonymous access",
                subTitle = "Skip login for all access"
            ) { Switch(holder.anonymous, holder::toggleAnonymous) }

            HorizontalDivider(color = cl.divider)

            SettingItem(
                AppIcons.VisibilityOff,
                "Read only",
                subTitle = "Client can't upload or delete"
            ) { Switch(holder.readOnly, holder::toggleReadOnly) }
        }

        SettingLayout("STORAGE") {
            SettingItem(
                AppIcons.Folder,
                "Shared directory",
                subTitle = "Root of shared files",
                onClick = { dirPickerLauncher.launch(null) }
            ) { Icon(AppIcons.ChevronRight, null) }
        }

        SettingLayout("AUTOMATION") {
            SettingItem(
                AppIcons.AndroidWifi,
                "Auto-start on Wi-FI",
                subTitle = "Start server when Wi-FI connects"
            ) { Switch(holder.autoConnectWifi, holder::toggleAutoConnectWifi) }
        }
        
        SettingLayout("RESET") {
            SettingItem(
                AppIcons.Refresh,
                "Reset to default",
                onClick = { holder.showResetConfirmDialog = true }
            ) { Icon(AppIcons.ChevronRight, null) }
        }

        Spacer(Modifier.windowInsetsPadding(WindowInsets.navigationBars))
    }
}

@Composable
private fun UIConfig.SettingLayout(title: String, modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Text(title, style = st.label)

    Column(
        modifier
            .fillMaxWidth()
            .background(cl.container, sh.container)
            .border(1.dp, cl.divider, sh.container)
            .padding(0.dp, 15.dp),
        Arrangement.spacedBy(10.dp),
        content = content
    )
}

@Composable
private fun UIConfig.Icon(icon: ImageVector, modifier: Modifier = Modifier) {
    Icon(icon, null, modifier
        .background(cl.iconContainer, sh.container)
        .padding(12.dp)
        .size(24.dp), tint = cl.icon)
}

@Composable
private fun UIConfig.SettingItem(
    icon: ImageVector,
    title: String,
    modifier: Modifier = Modifier,
    subTitle: String? = null,
    onClick: (() -> Unit)? = null,
    below: (@Composable () -> Unit)? = null,
    end: @Composable () -> Unit = {}
) {
    Row(
        modifier
            .fillMaxWidth()
            .clickable(remember { MutableInteractionSource() }, null) { onClick?.invoke() }
            .padding(dm.containerPad, 0.dp),
        Arrangement.spacedBy(10.dp),
        Alignment.CenterVertically
    ) {
        Icon(icon)
        if (subTitle == null && below == null) Text(title, Modifier.weight(1f), style = st.miniTitle)
        else Column(Modifier.weight(1f)) {
            Text(title, style = st.miniTitle)
            if (subTitle != null) Text(subTitle, style = st.label)
            if (below != null) below()
        }
        end()
    }
}

@Composable
fun UIConfig.DialogResetConfirm(holder: SettingHolder) {
    if (holder.showResetConfirmDialog) Dialog({ holder.showResetConfirmDialog = false }) {
        Column(
            Modifier
                .fillMaxWidth()
                .clip(sh.container)
                .background(cl.container)
                .warningCirclesBackground(this)
                .padding(dm.containerPad),
            Arrangement.spacedBy(5.dp),
            Alignment.CenterHorizontally
        ) {
            Column(
                Modifier.padding(0.dp, 20.dp),
                Arrangement.spacedBy(10.dp)
            ) {
                Icon(AppIcons.Refresh, null, Modifier
                    .background(cl.primaryContainer, sh.containerSmall)
                    .padding(10.dp)
                    .size(36.dp), cl.content)
                Text("Reset settings?", style = st.screenTitle)
                Text("Are you sure you want to reset the current setting?", style = st.content)
            }
            Row(
                Modifier.fillMaxWidth(),
                Arrangement.spacedBy(10.dp)
            ) {
                ButtonSimpleOutlined({ holder.showResetConfirmDialog = false }, Modifier.weight(1f)) { Text("Cancel") }
                ButtonSimple(holder::resetSettings, Modifier.weight(1f)) { Text("Reset") }
            }
        }
    }
}

@Preview(device = "spec:width=1080px,height=2840px,dpi=440")
@Composable
private fun SettingPreview() {
    FTPServerTheme {
        with(LocalUIConfig.current) {
            SettingScreen(remember { SettingHolder(TestFtpServerConfigRepository()) }, {})
        }
    }
}