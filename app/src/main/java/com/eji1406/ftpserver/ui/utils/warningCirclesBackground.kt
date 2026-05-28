package com.eji1406.ftpserver.ui.utils

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import com.eji1406.ftpserver.ui.config.UIConfig

fun Modifier.warningCirclesBackground(
    config: UIConfig
): Modifier = this.drawBehind {
    val w = size.width

    drawCircle(
        color = config.cl.dialogColor1,
        radius = w * 0.45f,
        center = Offset(w * 0.85f, 0f)
    )
    drawCircle(
        color = config.cl.dialogColor2,
        radius = w * 0.29f,
        center = Offset(w, size.height * 0.43f)
    )
    drawCircle(
        color = config.cl.dialogColor3,
        radius = w * 0.18f,
        center = Offset(w * 0.57f, size.height * 0.07f)
    )
}
