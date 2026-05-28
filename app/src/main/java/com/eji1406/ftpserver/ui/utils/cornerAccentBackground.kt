package com.eji1406.ftpserver.ui.utils

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.eji1406.ftpserver.ui.config.UIConfig

fun Modifier.cornerAccentBackground(
    config: UIConfig,
    cornerFraction: Float = 2.9f,
    alpha: Float = 0.18f,
): Modifier = this.drawBehind {
    val radius = minOf(size.width, size.height) * cornerFraction
    val brush = Brush.radialGradient(
        colors = listOf(
            config.cl.primary.copy(alpha = alpha),
            Color.Transparent,
        ),
        center = Offset.Zero,
        radius = radius,
    )
    drawRect(brush = brush, size = size)
}

fun Modifier.diagonalHatchBackground(
    config: UIConfig,
    stripeAlpha: Float = 0.2f,
    stripeSpacing: Dp = 8.dp,
    stripeWidth: Float = 1f,
): Modifier = this.drawBehind {
    val spacingPx = stripeSpacing.toPx()
    val paint = Paint().apply {
        this.color = config.cl.primary.copy(alpha = stripeAlpha)
        this.strokeWidth = stripeWidth
        this.isAntiAlias = true
    }
    val diag = size.width + size.height
    drawContext.canvas.save()
    drawContext.canvas.rotate(-45f, size.width / 2f, size.height / 2f)
    var x = -diag / 2f
    while (x < size.width + diag / 2f) {
        drawContext.canvas.drawLine(
            Offset(x, -diag / 2f),
            Offset(x, size.height + diag / 2f),
            paint,
        )
        x += spacingPx
    }
    drawContext.canvas.restore()
}
fun Modifier.dotMatrixBackground(
    config: UIConfig,
    dotRadius: Float = 2.2f,
    dotAlpha: Float = 0.38f,
    spacing: Dp = 26.dp,
): Modifier = this.drawBehind {
    val spacingPx = spacing.toPx()
    val dotColor = config.cl.primary.copy(alpha = dotAlpha)
    var y = spacingPx / 2f
    while (y < size.height) {
        var x = spacingPx / 2f
        while (x < size.width) {
            drawCircle(
                color = dotColor,
                radius = dotRadius,
                center = Offset(x, y),
            )
            x += spacingPx
        }
        y += spacingPx
    }
}

fun Modifier.cornerOrnamentBackground(
    config: UIConfig,
    cornerRadius: Dp = 14.dp
): Modifier = this.drawBehind {
    val radiusPx = cornerRadius.toPx()

    // Arc radii steps
    val radii = listOf(
        size.minDimension * 0.18f,
        size.minDimension * 0.28f,
        size.minDimension * 0.48f,
    )
    val alphas = listOf(0.25f, 0.15f, 0.08f)
    val strokes = listOf(1.8.dp.toPx(), 1.2.dp.toPx(), 0.8.dp.toPx())

    val corners = listOf(
        Offset(0f, 0f),                      // top-left
        Offset(size.width, 0f),              // top-right
        Offset(0f, size.height),             // bottom-left
        Offset(size.width, size.height),     // bottom-right
    )
    // bottom corners are more faded
    val cornerAlphaScale = listOf(0.3f, 0.3f, 0.2f, 0.2f)

    corners.forEachIndexed { ci, center ->
        radii.forEachIndexed { ri, radius ->
            drawCircle(
                color = config.cl.primary.copy(alpha = alphas[ri] * cornerAlphaScale[ci]),
                radius = radius,
                center = center,
                style = Stroke(width = strokes[ri])
            )
        }
    }
}