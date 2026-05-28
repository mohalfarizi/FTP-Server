package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.ListBullet: ImageVector
    get() {
        if (_ListBullet != null) {
            return _ListBullet!!
        }
        _ListBullet = ImageVector.Builder(
            name = "ListBullet",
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
                    moveTo(9f, 19f)
                    verticalLineTo(17f)
                    horizontalLineTo(21f)
                    verticalLineTo(19f)
                    horizontalLineTo(9f)
                    close()
                    moveTo(9f, 13f)
                    verticalLineTo(11f)
                    horizontalLineTo(21f)
                    verticalLineTo(13f)
                    horizontalLineTo(9f)
                    close()
                    moveTo(9f, 7f)
                    verticalLineTo(5f)
                    horizontalLineTo(21f)
                    verticalLineTo(7f)
                    horizontalLineTo(9f)
                    close()
                    moveTo(5f, 20f)
                    curveTo(4.45f, 20f, 3.979f, 19.804f, 3.588f, 19.413f)
                    curveTo(3.196f, 19.021f, 3f, 18.55f, 3f, 18f)
                    curveTo(3f, 17.45f, 3.196f, 16.979f, 3.588f, 16.587f)
                    curveTo(3.979f, 16.196f, 4.45f, 16f, 5f, 16f)
                    curveTo(5.55f, 16f, 6.021f, 16.196f, 6.412f, 16.587f)
                    curveTo(6.804f, 16.979f, 7f, 17.45f, 7f, 18f)
                    curveTo(7f, 18.55f, 6.804f, 19.021f, 6.412f, 19.413f)
                    curveTo(6.021f, 19.804f, 5.55f, 20f, 5f, 20f)
                    close()
                    moveTo(5f, 14f)
                    curveTo(4.45f, 14f, 3.979f, 13.804f, 3.588f, 13.413f)
                    curveTo(3.196f, 13.021f, 3f, 12.55f, 3f, 12f)
                    curveTo(3f, 11.45f, 3.196f, 10.979f, 3.588f, 10.587f)
                    curveTo(3.979f, 10.196f, 4.45f, 10f, 5f, 10f)
                    curveTo(5.55f, 10f, 6.021f, 10.196f, 6.412f, 10.587f)
                    curveTo(6.804f, 10.979f, 7f, 11.45f, 7f, 12f)
                    curveTo(7f, 12.55f, 6.804f, 13.021f, 6.412f, 13.413f)
                    curveTo(6.021f, 13.804f, 5.55f, 14f, 5f, 14f)
                    close()
                    moveTo(3.588f, 7.412f)
                    curveTo(3.196f, 7.021f, 3f, 6.55f, 3f, 6f)
                    curveTo(3f, 5.45f, 3.196f, 4.979f, 3.588f, 4.588f)
                    curveTo(3.979f, 4.196f, 4.45f, 4f, 5f, 4f)
                    curveTo(5.55f, 4f, 6.021f, 4.196f, 6.412f, 4.588f)
                    curveTo(6.804f, 4.979f, 7f, 5.45f, 7f, 6f)
                    curveTo(7f, 6.55f, 6.804f, 7.021f, 6.412f, 7.412f)
                    curveTo(6.021f, 7.804f, 5.55f, 8f, 5f, 8f)
                    curveTo(4.45f, 8f, 3.979f, 7.804f, 3.588f, 7.412f)
                    close()
                }
            }
        }.build()

        return _ListBullet!!
    }

@Suppress("ObjectPropertyName")
private var _ListBullet: ImageVector? = null
