package com.eji1406.ftpserver.ui.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.eji1406.ftpserver.ui.config.UIConfig
import com.eji1406.ftpserver.ui.icons.AppIcons
import com.eji1406.ftpserver.ui.icons.ArrowLeftAlt
import com.eji1406.ftpserver.ui.utils.bottomBorder

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UIConfig.TopBarSimple(title: String, modifier: Modifier = Modifier, navBack: (() -> Unit)? = null, scrollBehavior: TopAppBarScrollBehavior? = null, actions: @Composable RowScope.() -> Unit = {}) {
    TopAppBar(
        { Text(title, style = st.screenTitle) },
        modifier.bottomBorder(cl.divider),
        colors = cl.topBar,
        navigationIcon = { if (navBack != null) OutlinedIconButton(navBack, shape = sh.button) { Icon(AppIcons.ArrowLeftAlt, null) } },
        scrollBehavior = scrollBehavior,
        actions = actions
    )
}