package com.eji1406.ftpserver.ui.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.eji14.cattycat.ui.layout.BasicLayout
import com.eji1406.ftpserver.data.FtpServerState
import com.eji1406.ftpserver.data.TestFtpServerManager
import com.eji1406.ftpserver.data.config.TestFtpServerConfigRepository
import com.eji1406.ftpserver.ui.components.ButtonSimple
import com.eji1406.ftpserver.ui.components.ButtonSimpleOutlined
import com.eji1406.ftpserver.ui.components.ErrorIndicator
import com.eji1406.ftpserver.ui.components.TopBarSimple
import com.eji1406.ftpserver.ui.config.LocalUIConfig
import com.eji1406.ftpserver.ui.config.OutlineColors
import com.eji1406.ftpserver.ui.config.UIConfig
import com.eji1406.ftpserver.ui.icons.AppIcons
import com.eji1406.ftpserver.ui.icons.CheckSmall
import com.eji1406.ftpserver.ui.icons.CloseSmall
import com.eji1406.ftpserver.ui.icons.ContentCopy
import com.eji1406.ftpserver.ui.icons.Info
import com.eji1406.ftpserver.ui.icons.ListBullet
import com.eji1406.ftpserver.ui.icons.Person
import com.eji1406.ftpserver.ui.icons.Play
import com.eji1406.ftpserver.ui.icons.QrCode
import com.eji1406.ftpserver.ui.icons.Server
import com.eji1406.ftpserver.ui.icons.Settings
import com.eji1406.ftpserver.ui.icons.Share
import com.eji1406.ftpserver.ui.icons.Stop
import com.eji1406.ftpserver.ui.icons.VisibilityOff
import com.eji1406.ftpserver.ui.theme.FTPServerTheme
import com.eji1406.ftpserver.ui.utils.dotMatrixBackground
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UIConfig.HomeScreen(holder: HomeHolder, navToSetting: () -> Unit, navToLog: () -> Unit, modifier: Modifier = Modifier) {
    val scope = rememberCoroutineScope()
    val snackBarHostState = remember { SnackbarHostState() }
    val config by holder.serverConfig.collectAsStateWithLifecycle()
    val state by holder.serverState.collectAsStateWithLifecycle()
    val runningTimeStr by holder.runningTime.collectAsStateWithLifecycle()
    val uploadSpeed by holder.uploadSpeed.collectAsStateWithLifecycle()
    val downloadSpeed by holder.downloadSpeed.collectAsStateWithLifecycle()
    val clientCount by holder.clientCount.collectAsStateWithLifecycle()

    val isRunning by remember { derivedStateOf { state is FtpServerState.Running } }
    val address by remember { derivedStateOf { (state as? FtpServerState.Running)?.address ?: "" } }

    val homeColors = remember(isRunning) { cl.homeServerColors(isRunning) }

    DialogServerInfo(holder, config.username, config.password, { type, _ ->
        scope.launch { snackBarHostState.showSnackbar("$type copied") }
    })

    BasicLayout(
        modifier = modifier
            .background(cl.background)
            .dotMatrixBackground(this),
        holder = holder,
        background = Color.Unspecified,
        contentPadding = dm.layoutPad,
        contentArrangement = Arrangement.spacedBy(15.dp),
        topBar = { modifier ->
            TopBarSimple(
                "FTP Server",
                modifier,
                navBack = null
            ) {
                OutlinedIconButton(navToLog, Modifier.padding(end = 10.dp), shape = sh.button) { Icon(AppIcons.ListBullet, null) }
            }
        },
        snackBarHost = { SnackbarHost(snackBarHostState) }
    ) {
        Spacer(Modifier)

        Column(
            Modifier
                .fillMaxWidth()
                .background(cl.container, sh.container)
                .border(1.dp, cl.divider, sh.container)
//                .animatedBorder(isRunning, green, sh.container)
                .padding(0.dp, dm.containerPadBIg),
            Arrangement.spacedBy(12.dp),
            Alignment.CenterHorizontally
        ) {
            Box(
                Modifier
                    .background(homeColors.containerLow, sh.circle)
                    .border(3.dp, homeColors.primary, sh.circle)
                    .padding(15.dp)
                    .background(homeColors.container, sh.circle)
            ) {
                Icon(AppIcons.Server, null, Modifier
                    .padding(15.dp)
                    .size(30.dp), homeColors.content)
                if (isRunning) Spacer(Modifier
                    .padding(0.dp)
                    .align(Alignment.TopEnd)
                    .size(10.dp)
                    .background(homeColors.primary, sh.circle))
            }

            Column(
                Modifier,
                Arrangement.Top,
                Alignment.CenterHorizontally
            ) {
                Text(if (isRunning) "RUNNING" else "OFFLINE", style = st.miniTitle, color = homeColors.primary)
                Text(if (isRunning) runningTimeStr else "Server is not running", style = st.content)
            }

            if (isRunning) {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .padding(10.dp, 0.dp),
                    Arrangement.spacedBy(10.dp),
                    Alignment.CenterHorizontally
                ) {
                    Text("Address", style = st.label)
                    Text(address, style = st.serverAddress, color = homeColors.content)
                    FlowRow(
                        Modifier.fillMaxWidth(),
                        Arrangement.spacedBy(5.dp, Alignment.CenterHorizontally),
                        Arrangement.spacedBy(5.dp)
                    ) {
                        if (config.isReadOnly) CustomChip("read only", cl.yellowChips)
                        if (config.autoStartOnWifiConnect) CustomChip("auto-start", cl.indigoChips)
                        CustomChip(if (config.isAnonymous) "anon" else config.username, cl.greenChips)
                    }
                }

                HorizontalDivider(color = cl.divider)

                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(30.dp, 0.dp),
                    Arrangement.spacedBy(10.dp)
                ) {
                    CustomButton(AppIcons.Share, "share", {}, Modifier.weight(1f))
                    CustomButton(AppIcons.ContentCopy, "copy", {}, Modifier.weight(1f))
                    CustomButton(AppIcons.QrCode, "QR", {}, Modifier.weight(1f))
                }
            }

            val buttonModifier = Modifier
                .fillMaxWidth()
                .padding(20.dp, 0.dp)
                .padding(top = 5.dp)

            if (!isRunning) ButtonSimple({ holder.startServer() }, buttonModifier) {
                Icon(AppIcons.Play, null)
                Text("Start Server", style = st.button)
            }
            else ButtonSimple({ holder.stopServer() }, buttonModifier, cl.buttonError) {
                Icon(AppIcons.Stop, null)
                Text("Stop Server", style = st.button)
            }

            if (holder.errorReason != null) ErrorIndicator(holder.errorReason!!)
        }

        if (!isRunning) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .background(cl.container, sh.container)
                    .border(1.dp, cl.divider, sh.container)
            ) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(dm.containerPad, 10.dp),
                    Arrangement.SpaceBetween,
                    Alignment.CenterVertically
                ) {
                    Text("Configuration", Modifier, style = st.screenTitle)
                    OutlinedIconButton({ navToSetting() }, shape = sh.button) { Icon(AppIcons.Settings, null) }
                }
                HorizontalDivider(color = cl.divider)
                Row(
                    Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Max)
                ) {
                    Item1("Port", config.port.toString(), Modifier.weight(1f))
                    VerticalDivider(color = cl.divider)
                    if (config.isAnonymous) Item1("User", "Anon", Modifier.weight(1f))
                    else Box(Modifier.weight(1f).clickable { holder.showDialogServerInfo = true }) {
                        Item1("User", config.username)
                        Icon(AppIcons.Info, null, Modifier.align(Alignment.CenterEnd).padding(end = 20.dp).size(18.dp))
                    }
                }
                HorizontalDivider(color = cl.divider)
                ItemSetting("Read only", config.isReadOnly)
                ItemSetting("Anonymous access", config.isAnonymous)
                ItemSetting("Auto-start on WI-FI", config.autoStartOnWifiConnect)
            }
        } else {
            Row(
                Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Max)
                    .background(cl.container, sh.container)
                    .border(1.dp, cl.divider, sh.container)
                    .padding(10.dp),
                Arrangement.spacedBy(10.dp),
                Alignment.CenterVertically
            ) {
                Item2("Upload", uploadSpeed, Modifier.weight(1f), end = "MB/s")
                VerticalDivider(color = cl.divider)
                Item2("Download", downloadSpeed, Modifier.weight(1f), end = "MB/s")
                VerticalDivider(color = cl.divider)
                Item2("Clients", clientCount, Modifier.weight(1f))
            }
        }

        Spacer(Modifier.windowInsetsPadding(WindowInsets.navigationBars))
    }
}

@Composable
private fun UIConfig.Item1(title: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier.padding(15.dp, 10.dp),
        Arrangement.spacedBy(5.dp)
    ) {
        Text(title, style = st.label, maxLines = 1)
        Text(value, style = st.miniTitle, maxLines = 1)
    }
}

@Composable
private fun UIConfig.Item2(title: String, value: String, modifier: Modifier = Modifier, end: String = "") {
    Column(
        modifier.padding(5.dp, 10.dp),
        Arrangement.spacedBy(5.dp),
        Alignment.CenterHorizontally
    ) {
        Text(title, style = st.label, maxLines = 1)
        Row(
            Modifier,
            Arrangement.Start,
            Alignment.Bottom
        ) {
            Text(value, style = st.miniTitle, maxLines = 1)
            Text(end, style = st.label, maxLines = 1)
        }
    }
}

@Composable
private fun UIConfig.ItemSetting(
    title: String,
    checked: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier
            .fillMaxWidth()
            .padding(dm.containerPad, 10.dp),
        Arrangement.spacedBy(10.dp),
        Alignment.CenterVertically
    ) {
        Icon(
            if (checked) AppIcons.CheckSmall else AppIcons.CloseSmall,
            null,
            Modifier
                .size(24.dp)
                .background(if (checked) cl.primaryContainer else cl.tertiaryContainer, sh.containerSmall),
        )
        Text(title, style = st.content)
        Spacer(Modifier.weight(1f))
    }
}

@Composable
private fun UIConfig.CustomButton(icon: ImageVector, title: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    ButtonSimpleOutlined(onClick, modifier) {
        Icon(icon, null, Modifier
            .padding(end = 3.dp)
            .size(18.dp))
        Text(title, style = st.label, maxLines = 1)
    }
}

@Composable
private fun UIConfig.CustomChip(title: String, colors: OutlineColors, modifier: Modifier = Modifier) {
    Text(
        title,
        modifier
            .background(colors.container, sh.container)
            .border(1.dp, colors.divider, sh.container)
            .padding(8.dp, 2.dp),
        style = st.label,
        color = colors.content
    )
}

@Composable
private fun UIConfig.DialogServerInfo(holder: HomeHolder, username: String, password: String, onCopy: (String, String) -> Unit, modifier: Modifier = Modifier) {
    if (holder.showDialogServerInfo) Dialog({ holder.showDialogServerInfo = false }) {
        var showPassword by remember { mutableStateOf(false) }
        Column(
            modifier
                .fillMaxWidth()
                .background(cl.container, sh.container)
                .padding(0.dp, dm.containerPad)
        ) {
            Row(
                Modifier.fillMaxWidth().padding(dm.containerPad, 0.dp),
                Arrangement.spacedBy(10.dp),
                Alignment.CenterVertically
            ) {
                Icon(
                    AppIcons.Person, null,
                    Modifier.background(cl.primaryContainer, sh.circle).padding(10.dp).size(30.dp),
                    cl.onContainer
                )

                Column(
                    Modifier.weight(1f)
                ) {
                    Text("Server Info", style = st.screenTitle)
                    Text("Login credentials", style = st.content)
                }
            }

            HorizontalDivider(Modifier.padding(0.dp, dm.containerPad), color = cl.divider)

            Column(
                Modifier.fillMaxWidth().padding(dm.containerPad, 0.dp),
                Arrangement.spacedBy(10.dp)
            ) {
                Text("Username", style = st.miniTitle)
                Row(
                    Modifier.fillMaxWidth().border(1.dp, cl.divider, sh.containerSmall).padding(10.dp),
                    Arrangement.SpaceBetween,
                    Alignment.CenterVertically
                ) {
                    Text(username, style = st.textField, maxLines = 1)
                    IconButton({ onCopy("username", username) }, Modifier.size(30.dp)) { Icon(AppIcons.ContentCopy, null) }
                }
            }

            Column(
                Modifier.fillMaxWidth().padding(dm.containerPad, 0.dp),
                Arrangement.spacedBy(10.dp)
            ) {
                Spacer(Modifier)
                Text("Password", style = st.miniTitle)
                Row(
                    Modifier.fillMaxWidth().border(1.dp, cl.divider, sh.containerSmall).padding(10.dp),
                    Arrangement.spacedBy(10.dp),
                    Alignment.CenterVertically
                ) {
                    Text(if (showPassword) password else "******", style = st.textField, maxLines = 1)
                    Spacer(Modifier.weight(1f))
                    IconButton({ showPassword = !showPassword }, Modifier.size(30.dp)) { Icon(AppIcons.VisibilityOff, null) }
                    IconButton({ onCopy("password", password) }, Modifier.size(30.dp)) { Icon(AppIcons.ContentCopy, null) }
                }
            }

            HorizontalDivider(Modifier.padding(0.dp, dm.containerPad), color = cl.divider)

            ButtonSimple({ holder.showDialogServerInfo = false }, Modifier.fillMaxWidth().padding(dm.containerPad, 0.dp)) { Text("Close", style = st.button) }
        }

    }
}

@Preview
@Composable
private fun HomePreview() {
    FTPServerTheme {
        with(LocalUIConfig.current) {
            HomeScreen(remember { HomeHolder(TestFtpServerManager(), TestFtpServerConfigRepository()) }, {}, {})
        }
    }
}