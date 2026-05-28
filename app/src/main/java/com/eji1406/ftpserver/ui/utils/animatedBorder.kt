package com.eji1406.ftpserver.ui.utils

import androidx.compose.animation.core.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun Modifier.animatedBorder(
    show: Boolean,
    color: Color,
    shape: Shape,
    borderWidth: Dp = 3.dp
): Modifier = composed {
    val alpha by rememberInfiniteTransition(label = "border_alpha")
        .animateFloat(
            initialValue = 1f,
            targetValue = 0f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 1000, easing = LinearEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "border_alpha_value"
        )

    this.drawWithContent {
        drawContent()
        if (show) {
            val outline = shape.createOutline(size, layoutDirection, this)
            drawOutline(
                outline = outline,
                brush = SolidColor(color.copy(alpha = alpha)),
                style = Stroke(width = borderWidth.toPx())
            )
        }
    }
}