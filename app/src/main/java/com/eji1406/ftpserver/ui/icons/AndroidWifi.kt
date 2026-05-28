package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.AndroidWifi: ImageVector
    get() {
        if (_AndroidWifi != null) {
            return _AndroidWifi!!
        }
        _AndroidWifi = ImageVector.Builder(
            name = "AndroidWifi",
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
                    moveTo(2.725f, 10.725f)
                    lineTo(0.6f, 8.6f)
                    curveTo(2.133f, 7.117f, 3.883f, 5.979f, 5.85f, 5.188f)
                    curveTo(7.817f, 4.396f, 9.867f, 4f, 12f, 4f)
                    curveTo(14.133f, 4f, 16.183f, 4.396f, 18.15f, 5.188f)
                    curveTo(20.117f, 5.979f, 21.867f, 7.117f, 23.4f, 8.6f)
                    lineTo(21.275f, 10.725f)
                    curveTo(20.025f, 9.525f, 18.6f, 8.604f, 17f, 7.963f)
                    curveTo(15.4f, 7.321f, 13.733f, 7f, 12f, 7f)
                    curveTo(10.267f, 7f, 8.6f, 7.321f, 7f, 7.963f)
                    curveTo(5.4f, 8.604f, 3.975f, 9.525f, 2.725f, 10.725f)
                    close()
                    moveTo(6.95f, 14.95f)
                    lineTo(4.85f, 12.85f)
                    curveTo(5.833f, 11.933f, 6.937f, 11.229f, 8.162f, 10.738f)
                    curveTo(9.387f, 10.246f, 10.667f, 10f, 12f, 10f)
                    curveTo(13.333f, 10f, 14.613f, 10.246f, 15.837f, 10.738f)
                    curveTo(17.063f, 11.229f, 18.167f, 11.933f, 19.15f, 12.85f)
                    lineTo(17.05f, 14.95f)
                    curveTo(16.35f, 14.317f, 15.571f, 13.833f, 14.712f, 13.5f)
                    curveTo(13.854f, 13.167f, 12.95f, 13f, 12f, 13f)
                    curveTo(11.05f, 13f, 10.146f, 13.167f, 9.287f, 13.5f)
                    curveTo(8.429f, 13.833f, 7.65f, 14.317f, 6.95f, 14.95f)
                    close()
                    moveTo(10.587f, 19.413f)
                    curveTo(10.196f, 19.021f, 10f, 18.55f, 10f, 18f)
                    curveTo(10f, 17.45f, 10.196f, 16.979f, 10.587f, 16.587f)
                    curveTo(10.979f, 16.196f, 11.45f, 16f, 12f, 16f)
                    curveTo(12.55f, 16f, 13.021f, 16.196f, 13.413f, 16.587f)
                    curveTo(13.804f, 16.979f, 14f, 17.45f, 14f, 18f)
                    curveTo(14f, 18.55f, 13.804f, 19.021f, 13.413f, 19.413f)
                    curveTo(13.021f, 19.804f, 12.55f, 20f, 12f, 20f)
                    curveTo(11.45f, 20f, 10.979f, 19.804f, 10.587f, 19.413f)
                    close()
                }
            }
        }.build()

        return _AndroidWifi!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidWifi: ImageVector? = null
