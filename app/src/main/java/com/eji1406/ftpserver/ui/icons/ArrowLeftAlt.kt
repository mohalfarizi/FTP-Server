package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.ArrowLeftAlt: ImageVector
    get() {
        if (_ArrowLeftAlt != null) {
            return _ArrowLeftAlt!!
        }
        _ArrowLeftAlt = ImageVector.Builder(
            name = "ArrowLeftAlt",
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
                    moveTo(10f, 18f)
                    lineTo(4f, 12f)
                    lineTo(10f, 6f)
                    lineTo(11.4f, 7.45f)
                    lineTo(7.85f, 11f)
                    horizontalLineTo(20f)
                    verticalLineTo(13f)
                    horizontalLineTo(7.85f)
                    lineTo(11.4f, 16.55f)
                    lineTo(10f, 18f)
                    close()
                }
            }
        }.build()

        return _ArrowLeftAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeftAlt: ImageVector? = null
