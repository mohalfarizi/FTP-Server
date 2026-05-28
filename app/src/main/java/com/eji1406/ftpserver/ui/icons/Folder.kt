package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.Folder: ImageVector
    get() {
        if (_Folder != null) {
            return _Folder!!
        }
        _Folder = ImageVector.Builder(
            name = "Folder",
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
                    moveTo(4f, 20f)
                    curveTo(3.45f, 20f, 2.979f, 19.804f, 2.588f, 19.413f)
                    curveTo(2.196f, 19.021f, 2f, 18.55f, 2f, 18f)
                    verticalLineTo(6f)
                    curveTo(2f, 5.45f, 2.196f, 4.979f, 2.588f, 4.588f)
                    curveTo(2.979f, 4.196f, 3.45f, 4f, 4f, 4f)
                    horizontalLineTo(10f)
                    lineTo(12f, 6f)
                    horizontalLineTo(20f)
                    curveTo(20.55f, 6f, 21.021f, 6.196f, 21.413f, 6.588f)
                    curveTo(21.804f, 6.979f, 22f, 7.45f, 22f, 8f)
                    verticalLineTo(18f)
                    curveTo(22f, 18.55f, 21.804f, 19.021f, 21.413f, 19.413f)
                    curveTo(21.021f, 19.804f, 20.55f, 20f, 20f, 20f)
                    horizontalLineTo(4f)
                    close()
                    moveTo(4f, 18f)
                    horizontalLineTo(20f)
                    verticalLineTo(8f)
                    horizontalLineTo(11.175f)
                    lineTo(9.175f, 6f)
                    horizontalLineTo(4f)
                    verticalLineTo(18f)
                    close()
                }
            }
        }.build()

        return _Folder!!
    }

@Suppress("ObjectPropertyName")
private var _Folder: ImageVector? = null
