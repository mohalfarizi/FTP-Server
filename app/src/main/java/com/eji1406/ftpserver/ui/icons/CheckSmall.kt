package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.CheckSmall: ImageVector
    get() {
        if (_CheckSmall != null) {
            return _CheckSmall!!
        }
        _CheckSmall = ImageVector.Builder(
            name = "CheckSmall",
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
                    moveTo(10f, 16.4f)
                    lineTo(6f, 12.4f)
                    lineTo(7.4f, 11f)
                    lineTo(10f, 13.6f)
                    lineTo(16.6f, 7f)
                    lineTo(18f, 8.4f)
                    lineTo(10f, 16.4f)
                    close()
                }
            }
        }.build()

        return _CheckSmall!!
    }

@Suppress("ObjectPropertyName")
private var _CheckSmall: ImageVector? = null
