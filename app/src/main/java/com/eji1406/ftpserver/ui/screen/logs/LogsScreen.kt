package com.eji1406.ftpserver.ui.screen.logs

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.eji14.cattycat.navigation.NavigationHost
import com.eji14.cattycat.ui.layout.BasicLayout
import com.eji1406.ftpserver.ui.components.TopBarSimple
import com.eji1406.ftpserver.ui.config.UIConfig
import com.eji1406.ftpserver.ui.screen.logs.pages.LogClientScreen
import com.eji1406.ftpserver.ui.screen.logs.pages.LogLogScreen
import com.eji1406.ftpserver.ui.utils.dotMatrixBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UIConfig.LogsScreen(
    holder: LogsHolder,
    navBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollBehaviour = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    val nav = holder.nav

    BasicLayout(
        holder = holder,
        modifier = modifier
            .background(cl.background)
            .dotMatrixBackground(this),
        background = Color.Unspecified,
        contentPadding = dm.layoutPad,
        scrollBehavior = scrollBehaviour,
        scrollable = false,
        topBar = { modifier -> TopBarSimple("Logs", modifier, navBack, scrollBehaviour) }
    ) {
        Spacer(Modifier)

        LogTabs(holder)

        NavigationHost(nav, Modifier.weight(1f)) { page ->
            when (page) {
                LogPages.Clients -> LogClientScreen(holder)
                LogPages.Logs -> LogLogScreen()
            }
        }

    }
}

@Composable
private fun UIConfig.LogTabs(holder: LogsHolder, modifier: Modifier = Modifier) {
    Row(
        modifier
            .fillMaxWidth()
            .background(cl.container, sh.container)
            .border(1.dp, cl.divider, sh.container)
            .padding(10.dp),
        Arrangement.spacedBy(10.dp)
    ) {
        TabsItem("Clients", holder.tabAtClient, Modifier.weight(1f)) { holder.tabAtClient = true }
        TabsItem("Logs", !holder.tabAtClient, Modifier.weight(1f)) { holder.tabAtClient = false }
    }
}

@Composable
private fun UIConfig.TabsItem(label: String, selected: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val background = if (selected) cl.primary else Color.Transparent
    val contentColor = if (selected) cl.onColor else cl.content
    Box(
        modifier
            .background(background, sh.container)
            .clip(sh.container)
            .clickable(onClick = onClick)
            .padding(10.dp),
        Alignment.Center
    ) { Text(label, style = st.content, color = contentColor, maxLines = 1) }
}