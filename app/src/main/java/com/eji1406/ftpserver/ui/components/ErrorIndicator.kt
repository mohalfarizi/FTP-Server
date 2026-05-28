package com.eji1406.ftpserver.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.eji1406.ftpserver.ui.config.UIConfig
import com.eji1406.ftpserver.ui.icons.AppIcons
import com.eji1406.ftpserver.ui.icons.Warning

@Composable
fun UIConfig.ErrorIndicator(error: String, modifier: Modifier = Modifier) {
    Row(
        Modifier.padding(top = 10.dp).padding(20.dp, 0.dp),
        Arrangement.spacedBy(10.dp)
    ) {
        Icon(AppIcons.Warning, null, Modifier.size(18.dp), cl.error)
        Text(error, style = st.label, color = cl.error)
    }
}