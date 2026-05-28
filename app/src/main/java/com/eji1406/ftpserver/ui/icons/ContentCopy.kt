package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.ContentCopy: ImageVector
    get() {
        if (_ContentCopy != null) {
            return _ContentCopy!!
        }
        _ContentCopy = ImageVector.Builder(
            name = "ContentCopy",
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
                    moveTo(9f, 18f)
                    curveTo(8.45f, 18f, 7.979f, 17.804f, 7.588f, 17.413f)
                    curveTo(7.196f, 17.021f, 7f, 16.55f, 7f, 16f)
                    verticalLineTo(4f)
                    curveTo(7f, 3.45f, 7.196f, 2.979f, 7.588f, 2.588f)
                    curveTo(7.979f, 2.196f, 8.45f, 2f, 9f, 2f)
                    horizontalLineTo(18f)
                    curveTo(18.55f, 2f, 19.021f, 2.196f, 19.413f, 2.588f)
                    curveTo(19.804f, 2.979f, 20f, 3.45f, 20f, 4f)
                    verticalLineTo(16f)
                    curveTo(20f, 16.55f, 19.804f, 17.021f, 19.413f, 17.413f)
                    curveTo(19.021f, 17.804f, 18.55f, 18f, 18f, 18f)
                    horizontalLineTo(9f)
                    close()
                    moveTo(9f, 16f)
                    horizontalLineTo(18f)
                    verticalLineTo(4f)
                    horizontalLineTo(9f)
                    verticalLineTo(16f)
                    close()
                    moveTo(5f, 22f)
                    curveTo(4.45f, 22f, 3.979f, 21.804f, 3.588f, 21.413f)
                    curveTo(3.196f, 21.021f, 3f, 20.55f, 3f, 20f)
                    verticalLineTo(6f)
                    horizontalLineTo(5f)
                    verticalLineTo(20f)
                    horizontalLineTo(16f)
                    verticalLineTo(22f)
                    horizontalLineTo(5f)
                    close()
                }
            }
        }.build()

        return _ContentCopy!!
    }

@Suppress("ObjectPropertyName")
private var _ContentCopy: ImageVector? = null
