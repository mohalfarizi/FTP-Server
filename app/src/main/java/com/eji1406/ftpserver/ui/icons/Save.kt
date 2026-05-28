package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.Save: ImageVector
    get() {
        if (_Save != null) {
            return _Save!!
        }
        _Save = ImageVector.Builder(
            name = "Save",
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
                    moveTo(21f, 7f)
                    verticalLineTo(19f)
                    curveTo(21f, 19.55f, 20.804f, 20.021f, 20.413f, 20.413f)
                    curveTo(20.021f, 20.804f, 19.55f, 21f, 19f, 21f)
                    horizontalLineTo(5f)
                    curveTo(4.45f, 21f, 3.979f, 20.804f, 3.588f, 20.413f)
                    curveTo(3.196f, 20.021f, 3f, 19.55f, 3f, 19f)
                    verticalLineTo(5f)
                    curveTo(3f, 4.45f, 3.196f, 3.979f, 3.588f, 3.588f)
                    curveTo(3.979f, 3.196f, 4.45f, 3f, 5f, 3f)
                    horizontalLineTo(17f)
                    lineTo(21f, 7f)
                    close()
                    moveTo(19f, 7.85f)
                    lineTo(16.15f, 5f)
                    horizontalLineTo(5f)
                    verticalLineTo(19f)
                    horizontalLineTo(19f)
                    verticalLineTo(7.85f)
                    close()
                    moveTo(14.125f, 17.125f)
                    curveTo(14.708f, 16.542f, 15f, 15.833f, 15f, 15f)
                    curveTo(15f, 14.167f, 14.708f, 13.458f, 14.125f, 12.875f)
                    curveTo(13.542f, 12.292f, 12.833f, 12f, 12f, 12f)
                    curveTo(11.167f, 12f, 10.458f, 12.292f, 9.875f, 12.875f)
                    curveTo(9.292f, 13.458f, 9f, 14.167f, 9f, 15f)
                    curveTo(9f, 15.833f, 9.292f, 16.542f, 9.875f, 17.125f)
                    curveTo(10.458f, 17.708f, 11.167f, 18f, 12f, 18f)
                    curveTo(12.833f, 18f, 13.542f, 17.708f, 14.125f, 17.125f)
                    close()
                    moveTo(6f, 10f)
                    horizontalLineTo(15f)
                    verticalLineTo(6f)
                    horizontalLineTo(6f)
                    verticalLineTo(10f)
                    close()
                }
            }
        }.build()

        return _Save!!
    }

@Suppress("ObjectPropertyName")
private var _Save: ImageVector? = null
