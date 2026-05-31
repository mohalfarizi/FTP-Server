package com.eji1406.ftpserver.ui.screen.logs.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.eji1406.ftpserver.data.FtpClient
import com.eji1406.ftpserver.data.FtpLogType
import com.eji1406.ftpserver.data.repository.TestFtpLogRepository
import com.eji1406.ftpserver.ui.config.LocalUIConfig
import com.eji1406.ftpserver.ui.config.OutlineColors
import com.eji1406.ftpserver.ui.config.UIConfig
import com.eji1406.ftpserver.ui.icons.AppIcons
import com.eji1406.ftpserver.ui.icons.ArrowDown
import com.eji1406.ftpserver.ui.icons.ArrowUp
import com.eji1406.ftpserver.ui.icons.File
import com.eji1406.ftpserver.ui.icons.Laptop
import com.eji1406.ftpserver.ui.screen.logs.LogPages
import com.eji1406.ftpserver.ui.screen.logs.LogsHolder
import com.eji1406.ftpserver.ui.screen.logs.LogsScreen
import com.eji1406.ftpserver.ui.theme.FTPServerTheme
import kotlinx.coroutines.delay

@Composable
fun UIConfig.LogClientScreen(holder: LogsHolder, modifier: Modifier = Modifier) {
    val clients by holder.clients.collectAsStateWithLifecycle()

    LazyColumn(
        modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text("${clients.size} CONNECTED", style = st.label)
        }

        items(clients.size, { clients[it].id }) {
            ClientItem(clients[it])
        }
    }
}

@Composable
private fun UIConfig.ClientItem(
    client: FtpClient,
    modifier: Modifier = Modifier
) {
    var elapsedTime by remember { mutableStateOf("0m 0s") }
    val transferSpeed by client.transferSpeed.collectAsStateWithLifecycle()
    val transfer by client.activeTransfer.collectAsStateWithLifecycle(null)

    LaunchedEffect(client.lastAuthStatus) {
        when(client.lastAuthStatus) {
            FtpClient.AuthStatus.SUCCESS -> {
                val start = System.currentTimeMillis()
                while (true) {
                    delay(1000)
                    elapsedTime = formatElapsed(System.currentTimeMillis() - start)
                }
            }
            else -> {
                val start = System.currentTimeMillis()
                while (true) {
                    elapsedTime = formatLastSeen(client.lastSeenAt)
                    delay(19000)
                }
            }
        }
    }

    Column(
        modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp)
            .background(cl.container, sh.container)
            .border(1.dp, cl.divider, sh.container)
            .padding(15.dp),
        Arrangement.spacedBy(5.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(0.dp, 5.dp),
            Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                AppIcons.Laptop, null,
                Modifier
                    .background(cl.background, sh.circle)
                    .padding(15.dp)
                    .size(20.dp),
                cl.icon
            )
            Column(Modifier, Arrangement.spacedBy(5.dp)) {
                Text(client.address, style = st.miniTitle)

                // Auth status chip
                when (client.lastAuthStatus) {
                    FtpClient.AuthStatus.SUCCESS ->
                        CustomChip("auth ok", cl.greenChips)
                    FtpClient.AuthStatus.FAIL ->
                        CustomChip("auth fail", cl.redChips)
                    null ->
                        CustomChip("not authed", cl.grayChips)
                }
            }
            Column(Modifier.weight(1f), Arrangement.spacedBy(5.dp), Alignment.End) {
                Text(elapsedTime, style = st.label)

                // Transfer status chip
                if (transfer != null && transfer!!.endedAt == null) {
                    val label = when (transfer!!.type) {
                        FtpLogType.UPLOAD -> "uploading"
                        FtpLogType.DOWNLOAD -> "downloading"
                        FtpLogType.APPEND -> "appending"
                        FtpLogType.DELETE -> "deleting"
                        else -> "transferring"
                    }
                    val colors = when (transfer!!.type) {
                        FtpLogType.DOWNLOAD -> cl.greenChips
                        FtpLogType.UPLOAD -> cl.indigoChips
                        FtpLogType.DELETE -> cl.redChips
                        else -> cl.grayChips
                    }
                    CustomChip(label, colors)
                }
            }
        }

        if (client.lastAuthStatus == FtpClient.AuthStatus.SUCCESS) Row(Modifier, Arrangement.spacedBy(10.dp)) {
            StreamItem(true, transferSpeed.first, Modifier.weight(1f))
            StreamItem(false, transferSpeed.second, Modifier.weight(1f))
        }

        // Active transfer file + progress
        if (transfer != null) {
            Row(Modifier, Arrangement.spacedBy(10.dp), Alignment.CenterVertically) {
                Icon(AppIcons.File, null, Modifier.size(18.dp), cl.icon)
                Text(transfer?.fileName ?: "", style = st.content, maxLines = 1, overflow = TextOverflow.StartEllipsis)
            }
            LinearProgressIndicator(Modifier.fillMaxWidth())
        }

        if (client.lastAuthStatus == FtpClient.AuthStatus.SUCCESS) {
            HorizontalDivider(Modifier.padding(0.dp, 10.dp), color = cl.divider)
            ItemLabel("current path", client.currentPath ?: "—")
            ItemLabel("last action", client.lastAction?.name ?: "—")
        }
    }
}

private fun formatLastSeen(lastSeenAt: Long): String {
    val diff = System.currentTimeMillis() - lastSeenAt
    return when {
        diff < 5_000 -> "just now"
        diff < 60_000 -> "${diff / 1000}s ago"
        diff < 3_600_000 -> "${diff / 60_000}m ago"
        else -> "${diff / 3_600_000}h ago"
    }
}

private fun formatElapsed(elapsedMs: Long): String {
    val totalSeconds = elapsedMs / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return "${minutes}m ${seconds}s"
}
@Composable
private fun UIConfig.StreamItem(upload: Boolean, value: String, modifier: Modifier = Modifier) {
    val icon = if (upload) AppIcons.ArrowUp else AppIcons.ArrowDown
    val color = if (upload) cl.green else cl.error
    Row(
        modifier
            .background(cl.background, sh.container)
            .padding(10.dp),
        Arrangement.spacedBy(10.dp),
        Alignment.CenterVertically
    ) {
        Icon(icon, null, Modifier.size(18.dp), color)
        Column {
            Text(if (upload) "Upload" else "Download", style = st.label, maxLines = 1)
            Row(Modifier, Arrangement.Start, Alignment.Bottom) {
                Text(value, style = st.miniTitle, maxLines = 1)
                Text("mb/s", style = st.label)
            }
        }
    }
}

@Composable
private fun UIConfig.ItemLabel(label: String, value: String, modifier: Modifier = Modifier) {
    Row(
        modifier.fillMaxWidth(),
        Arrangement.SpaceBetween,
        Alignment.CenterVertically
    ) {
        Text(label, style = st.label, maxLines = 1)
        Text(
            value,
            Modifier.weight(1f),
            style = st.label,
            color = cl.content,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End,
            overflow = TextOverflow.StartEllipsis,
            maxLines = 1
        )
    }
}

@Composable
private fun UIConfig.CustomChip(title: String, colors: OutlineColors, modifier: Modifier = Modifier) {
    Text(
        title,
        modifier
            .background(colors.container, sh.container)
            .padding(8.dp, 2.dp),
        style = st.label,
        color = colors.content
    )
}


@Preview
@Composable
private fun LogClientPreview() {
    FTPServerTheme {
        with(LocalUIConfig.current) {
            LogsScreen(remember { LogsHolder(LogPages.Clients, TestFtpLogRepository()) }, {})
        }
    }
}