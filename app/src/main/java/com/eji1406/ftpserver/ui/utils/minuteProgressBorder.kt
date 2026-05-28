package com.eji1406.ftpserver.ui.utils

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.addOutline
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun Modifier.minuteProgressBorder(
    seconds: Float,
    color: Color,
    shape: Shape,
    strokeWidth: Dp = 4.dp,
): Modifier = this.drawWithContent {
    drawContent()

    val progress = (seconds % 60f) / 60f
    if (progress == 0f) return@drawWithContent

    val stroke = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)

    val outline = shape.createOutline(size, layoutDirection, this)
    val shapePath = Path().apply { addOutline(outline) }

    val pathMeasure = PathMeasure().apply { setPath(shapePath, false) }
    val totalLength = pathMeasure.length

    // Find top-center: sample points along the path to find closest to top-center
    val topCenter = Offset(size.width / 2f, 0f)
    var startDistance = 0f
    var minDist = Float.MAX_VALUE
    val steps = 1000
    for (i in 0..steps) {
        val d = (i / steps.toFloat()) * totalLength
        val sampledPath = Path()
        pathMeasure.getSegment(d, d + 0.01f, sampledPath, true)
        val bounds = androidx.compose.ui.geometry.Rect(0f, 0f, 0f, 0f)
        val pathBounds = sampledPath.getBounds()
        val point = Offset(pathBounds.left, pathBounds.top)
        val dx = point.x - topCenter.x
        val dy = point.y - topCenter.y
        val dist = dx * dx + dy * dy
        if (dist < minDist) {
            minDist = dist
            startDistance = d
        }
    }

    val drawnLength = totalLength * progress
    val endDistance = startDistance + drawnLength

    if (endDistance <= totalLength) {
        // simple case: no wrap
        val segmentPath = Path()
        pathMeasure.getSegment(startDistance, endDistance, segmentPath, true)
        drawPath(segmentPath, color, style = stroke)
    } else {
        // wrap around: draw two segments separately
        val firstPath = Path()
        pathMeasure.getSegment(startDistance, totalLength, firstPath, true)
        drawPath(firstPath, color, style = stroke)

        val secondPath = Path()
        pathMeasure.getSegment(0f, endDistance - totalLength, secondPath, true)
        drawPath(secondPath, color, style = stroke)
    }
}