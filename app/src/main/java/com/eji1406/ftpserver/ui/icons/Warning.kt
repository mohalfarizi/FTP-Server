package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.Warning: ImageVector
    get() {
        if (_Warning != null) {
            return _Warning!!
        }
        _Warning = ImageVector.Builder(
            name = "Warning",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            group(
                clipPathData = PathData {
                    moveTo(0f, 0f)
                    horizontalLineToRelative(24f)
                    verticalLineToRelative(24f)
                    horizontalLineToRelative(-24f)
                    close()
                }
            ) {
                path(fill = SolidColor(Color(0xFF1C1B1F))) {
                    moveTo(1f, 21f)
                    lineTo(12f, 2f)
                    lineTo(23f, 21f)
                    horizontalLineTo(1f)
                    close()
                    moveTo(4.45f, 19f)
                    horizontalLineTo(19.55f)
                    lineTo(12f, 6f)
                    lineTo(4.45f, 19f)
                    close()
                    moveTo(12.712f, 17.712f)
                    curveTo(12.904f, 17.521f, 13f, 17.283f, 13f, 17f)
                    curveTo(13f, 16.717f, 12.904f, 16.479f, 12.712f, 16.288f)
                    curveTo(12.521f, 16.096f, 12.283f, 16f, 12f, 16f)
                    curveTo(11.717f, 16f, 11.479f, 16.096f, 11.288f, 16.288f)
                    curveTo(11.096f, 16.479f, 11f, 16.717f, 11f, 17f)
                    curveTo(11f, 17.283f, 11.096f, 17.521f, 11.288f, 17.712f)
                    curveTo(11.479f, 17.904f, 11.717f, 18f, 12f, 18f)
                    curveTo(12.283f, 18f, 12.521f, 17.904f, 12.712f, 17.712f)
                    close()
                    moveTo(11f, 15f)
                    horizontalLineTo(13f)
                    verticalLineTo(10f)
                    horizontalLineTo(11f)
                    verticalLineTo(15f)
                    close()
                }
            }
        }.build()

        return _Warning!!
    }

@Suppress("ObjectPropertyName")
private var _Warning: ImageVector? = null
