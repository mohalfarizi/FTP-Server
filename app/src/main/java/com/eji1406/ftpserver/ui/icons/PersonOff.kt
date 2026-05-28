package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.PersonOff: ImageVector
    get() {
        if (_PersonOff != null) {
            return _PersonOff!!
        }
        _PersonOff = ImageVector.Builder(
            name = "PersonOff",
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
                    moveTo(19.775f, 22.625f)
                    lineTo(17.15f, 20f)
                    horizontalLineTo(4f)
                    verticalLineTo(17.2f)
                    curveTo(4f, 16.633f, 4.146f, 16.112f, 4.438f, 15.637f)
                    curveTo(4.729f, 15.163f, 5.117f, 14.8f, 5.6f, 14.55f)
                    curveTo(6.35f, 14.167f, 7.113f, 13.858f, 7.887f, 13.625f)
                    curveTo(8.663f, 13.392f, 9.45f, 13.217f, 10.25f, 13.1f)
                    lineTo(1.375f, 4.225f)
                    lineTo(2.8f, 2.8f)
                    lineTo(21.2f, 21.2f)
                    lineTo(19.775f, 22.625f)
                    close()
                    moveTo(6f, 18f)
                    horizontalLineTo(15.15f)
                    lineTo(12.15f, 15f)
                    horizontalLineTo(12f)
                    curveTo(11.067f, 15f, 10.142f, 15.113f, 9.225f, 15.337f)
                    curveTo(8.308f, 15.563f, 7.4f, 15.9f, 6.5f, 16.35f)
                    curveTo(6.35f, 16.433f, 6.229f, 16.55f, 6.137f, 16.7f)
                    curveTo(6.046f, 16.85f, 6f, 17.017f, 6f, 17.2f)
                    verticalLineTo(18f)
                    close()
                    moveTo(18.4f, 14.55f)
                    curveTo(18.883f, 14.783f, 19.267f, 15.137f, 19.55f, 15.613f)
                    curveTo(19.833f, 16.087f, 19.983f, 16.6f, 20f, 17.15f)
                    lineTo(16.65f, 13.8f)
                    curveTo(16.95f, 13.917f, 17.246f, 14.033f, 17.538f, 14.15f)
                    curveTo(17.829f, 14.267f, 18.117f, 14.4f, 18.4f, 14.55f)
                    close()
                    moveTo(14.2f, 11.35f)
                    lineTo(12.725f, 9.875f)
                    curveTo(13.108f, 9.725f, 13.417f, 9.479f, 13.65f, 9.138f)
                    curveTo(13.883f, 8.796f, 14f, 8.417f, 14f, 8f)
                    curveTo(14f, 7.45f, 13.804f, 6.979f, 13.413f, 6.588f)
                    curveTo(13.021f, 6.196f, 12.55f, 6f, 12f, 6f)
                    curveTo(11.583f, 6f, 11.204f, 6.117f, 10.863f, 6.35f)
                    curveTo(10.521f, 6.583f, 10.275f, 6.892f, 10.125f, 7.275f)
                    lineTo(8.65f, 5.8f)
                    curveTo(9.033f, 5.233f, 9.517f, 4.792f, 10.1f, 4.475f)
                    curveTo(10.683f, 4.158f, 11.317f, 4f, 12f, 4f)
                    curveTo(13.1f, 4f, 14.042f, 4.392f, 14.825f, 5.175f)
                    curveTo(15.608f, 5.958f, 16f, 6.9f, 16f, 8f)
                    curveTo(16f, 8.683f, 15.842f, 9.317f, 15.525f, 9.9f)
                    curveTo(15.208f, 10.483f, 14.767f, 10.967f, 14.2f, 11.35f)
                    close()
                }
            }
        }.build()

        return _PersonOff!!
    }

@Suppress("ObjectPropertyName")
private var _PersonOff: ImageVector? = null
