package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.Lock: ImageVector
    get() {
        if (_Lock != null) {
            return _Lock!!
        }
        _Lock = ImageVector.Builder(
            name = "Lock",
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
                    moveTo(6f, 22f)
                    curveTo(5.45f, 22f, 4.979f, 21.804f, 4.588f, 21.413f)
                    curveTo(4.196f, 21.021f, 4f, 20.55f, 4f, 20f)
                    verticalLineTo(10f)
                    curveTo(4f, 9.45f, 4.196f, 8.979f, 4.588f, 8.587f)
                    curveTo(4.979f, 8.196f, 5.45f, 8f, 6f, 8f)
                    horizontalLineTo(7f)
                    verticalLineTo(6f)
                    curveTo(7f, 4.617f, 7.488f, 3.438f, 8.462f, 2.463f)
                    curveTo(9.438f, 1.487f, 10.617f, 1f, 12f, 1f)
                    curveTo(13.383f, 1f, 14.563f, 1.487f, 15.538f, 2.463f)
                    curveTo(16.513f, 3.438f, 17f, 4.617f, 17f, 6f)
                    verticalLineTo(8f)
                    horizontalLineTo(18f)
                    curveTo(18.55f, 8f, 19.021f, 8.196f, 19.413f, 8.587f)
                    curveTo(19.804f, 8.979f, 20f, 9.45f, 20f, 10f)
                    verticalLineTo(20f)
                    curveTo(20f, 20.55f, 19.804f, 21.021f, 19.413f, 21.413f)
                    curveTo(19.021f, 21.804f, 18.55f, 22f, 18f, 22f)
                    horizontalLineTo(6f)
                    close()
                    moveTo(6f, 20f)
                    horizontalLineTo(18f)
                    verticalLineTo(10f)
                    horizontalLineTo(6f)
                    verticalLineTo(20f)
                    close()
                    moveTo(13.413f, 16.413f)
                    curveTo(13.804f, 16.021f, 14f, 15.55f, 14f, 15f)
                    curveTo(14f, 14.45f, 13.804f, 13.979f, 13.413f, 13.587f)
                    curveTo(13.021f, 13.196f, 12.55f, 13f, 12f, 13f)
                    curveTo(11.45f, 13f, 10.979f, 13.196f, 10.587f, 13.587f)
                    curveTo(10.196f, 13.979f, 10f, 14.45f, 10f, 15f)
                    curveTo(10f, 15.55f, 10.196f, 16.021f, 10.587f, 16.413f)
                    curveTo(10.979f, 16.804f, 11.45f, 17f, 12f, 17f)
                    curveTo(12.55f, 17f, 13.021f, 16.804f, 13.413f, 16.413f)
                    close()
                    moveTo(9f, 8f)
                    horizontalLineTo(15f)
                    verticalLineTo(6f)
                    curveTo(15f, 5.167f, 14.708f, 4.458f, 14.125f, 3.875f)
                    curveTo(13.542f, 3.292f, 12.833f, 3f, 12f, 3f)
                    curveTo(11.167f, 3f, 10.458f, 3.292f, 9.875f, 3.875f)
                    curveTo(9.292f, 4.458f, 9f, 5.167f, 9f, 6f)
                    verticalLineTo(8f)
                    close()
                }
            }
        }.build()

        return _Lock!!
    }

@Suppress("ObjectPropertyName")
private var _Lock: ImageVector? = null
