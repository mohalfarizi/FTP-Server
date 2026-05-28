package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.Server: ImageVector
    get() {
        if (_Server != null) {
            return _Server!!
        }
        _Server = ImageVector.Builder(
            name = "Server",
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
                    moveTo(7.5f, 6f)
                    curveTo(7.083f, 6f, 6.729f, 6.146f, 6.438f, 6.438f)
                    curveTo(6.146f, 6.729f, 6f, 7.083f, 6f, 7.5f)
                    curveTo(6f, 7.917f, 6.146f, 8.271f, 6.438f, 8.563f)
                    curveTo(6.729f, 8.854f, 7.083f, 9f, 7.5f, 9f)
                    curveTo(7.917f, 9f, 8.271f, 8.854f, 8.563f, 8.563f)
                    curveTo(8.854f, 8.271f, 9f, 7.917f, 9f, 7.5f)
                    curveTo(9f, 7.083f, 8.854f, 6.729f, 8.563f, 6.438f)
                    curveTo(8.271f, 6.146f, 7.917f, 6f, 7.5f, 6f)
                    close()
                    moveTo(7.5f, 16f)
                    curveTo(7.083f, 16f, 6.729f, 16.146f, 6.438f, 16.438f)
                    curveTo(6.146f, 16.729f, 6f, 17.083f, 6f, 17.5f)
                    curveTo(6f, 17.917f, 6.146f, 18.271f, 6.438f, 18.563f)
                    curveTo(6.729f, 18.854f, 7.083f, 19f, 7.5f, 19f)
                    curveTo(7.917f, 19f, 8.271f, 18.854f, 8.563f, 18.563f)
                    curveTo(8.854f, 18.271f, 9f, 17.917f, 9f, 17.5f)
                    curveTo(9f, 17.083f, 8.854f, 16.729f, 8.563f, 16.438f)
                    curveTo(8.271f, 16.146f, 7.917f, 16f, 7.5f, 16f)
                    close()
                    moveTo(4f, 3f)
                    horizontalLineTo(20f)
                    curveTo(20.283f, 3f, 20.521f, 3.096f, 20.712f, 3.287f)
                    curveTo(20.904f, 3.479f, 21f, 3.717f, 21f, 4f)
                    verticalLineTo(11f)
                    curveTo(21f, 11.283f, 20.904f, 11.521f, 20.712f, 11.712f)
                    curveTo(20.521f, 11.904f, 20.283f, 12f, 20f, 12f)
                    horizontalLineTo(4f)
                    curveTo(3.717f, 12f, 3.479f, 11.904f, 3.287f, 11.712f)
                    curveTo(3.096f, 11.521f, 3f, 11.283f, 3f, 11f)
                    verticalLineTo(4f)
                    curveTo(3f, 3.717f, 3.096f, 3.479f, 3.287f, 3.287f)
                    curveTo(3.479f, 3.096f, 3.717f, 3f, 4f, 3f)
                    close()
                    moveTo(5f, 5f)
                    verticalLineTo(10f)
                    horizontalLineTo(19f)
                    verticalLineTo(5f)
                    horizontalLineTo(5f)
                    close()
                    moveTo(4f, 13f)
                    horizontalLineTo(20f)
                    curveTo(20.283f, 13f, 20.521f, 13.096f, 20.712f, 13.288f)
                    curveTo(20.904f, 13.479f, 21f, 13.717f, 21f, 14f)
                    verticalLineTo(21f)
                    curveTo(21f, 21.283f, 20.904f, 21.521f, 20.712f, 21.712f)
                    curveTo(20.521f, 21.904f, 20.283f, 22f, 20f, 22f)
                    horizontalLineTo(4f)
                    curveTo(3.717f, 22f, 3.479f, 21.904f, 3.287f, 21.712f)
                    curveTo(3.096f, 21.521f, 3f, 21.283f, 3f, 21f)
                    verticalLineTo(14f)
                    curveTo(3f, 13.717f, 3.096f, 13.479f, 3.287f, 13.288f)
                    curveTo(3.479f, 13.096f, 3.717f, 13f, 4f, 13f)
                    close()
                    moveTo(5f, 15f)
                    verticalLineTo(20f)
                    horizontalLineTo(19f)
                    verticalLineTo(15f)
                    horizontalLineTo(5f)
                    close()
                }
            }
        }.build()

        return _Server!!
    }

@Suppress("ObjectPropertyName")
private var _Server: ImageVector? = null
