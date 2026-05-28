package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.Port: ImageVector
    get() {
        if (_Port != null) {
            return _Port!!
        }
        _Port = ImageVector.Builder(
            name = "Port",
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
                    moveTo(7f, 22f)
                    curveTo(6.167f, 22f, 5.458f, 21.708f, 4.875f, 21.125f)
                    curveTo(4.292f, 20.542f, 4f, 19.833f, 4f, 19f)
                    curveTo(4f, 18.35f, 4.188f, 17.767f, 4.563f, 17.25f)
                    curveTo(4.938f, 16.733f, 5.417f, 16.375f, 6f, 16.175f)
                    verticalLineTo(7.825f)
                    curveTo(5.417f, 7.625f, 4.938f, 7.267f, 4.563f, 6.75f)
                    curveTo(4.188f, 6.233f, 4f, 5.65f, 4f, 5f)
                    curveTo(4f, 4.167f, 4.292f, 3.458f, 4.875f, 2.875f)
                    curveTo(5.458f, 2.292f, 6.167f, 2f, 7f, 2f)
                    curveTo(7.833f, 2f, 8.542f, 2.292f, 9.125f, 2.875f)
                    curveTo(9.708f, 3.458f, 10f, 4.167f, 10f, 5f)
                    curveTo(10f, 5.65f, 9.813f, 6.233f, 9.438f, 6.75f)
                    curveTo(9.063f, 7.267f, 8.583f, 7.625f, 8f, 7.825f)
                    verticalLineTo(12f)
                    curveTo(8.417f, 11.683f, 8.879f, 11.438f, 9.387f, 11.262f)
                    curveTo(9.896f, 11.087f, 10.433f, 11f, 11f, 11f)
                    horizontalLineTo(13f)
                    curveTo(13.833f, 11f, 14.542f, 10.708f, 15.125f, 10.125f)
                    curveTo(15.708f, 9.542f, 16f, 8.833f, 16f, 8f)
                    verticalLineTo(7.825f)
                    curveTo(15.417f, 7.625f, 14.938f, 7.267f, 14.563f, 6.75f)
                    curveTo(14.188f, 6.233f, 14f, 5.65f, 14f, 5f)
                    curveTo(14f, 4.167f, 14.292f, 3.458f, 14.875f, 2.875f)
                    curveTo(15.458f, 2.292f, 16.167f, 2f, 17f, 2f)
                    curveTo(17.833f, 2f, 18.542f, 2.292f, 19.125f, 2.875f)
                    curveTo(19.708f, 3.458f, 20f, 4.167f, 20f, 5f)
                    curveTo(20f, 5.65f, 19.813f, 6.233f, 19.438f, 6.75f)
                    curveTo(19.063f, 7.267f, 18.583f, 7.625f, 18f, 7.825f)
                    verticalLineTo(8f)
                    curveTo(18f, 9.383f, 17.513f, 10.563f, 16.538f, 11.538f)
                    curveTo(15.563f, 12.512f, 14.383f, 13f, 13f, 13f)
                    horizontalLineTo(11f)
                    curveTo(10.167f, 13f, 9.458f, 13.292f, 8.875f, 13.875f)
                    curveTo(8.292f, 14.458f, 8f, 15.167f, 8f, 16f)
                    verticalLineTo(16.175f)
                    curveTo(8.583f, 16.375f, 9.063f, 16.733f, 9.438f, 17.25f)
                    curveTo(9.813f, 17.767f, 10f, 18.35f, 10f, 19f)
                    curveTo(10f, 19.833f, 9.708f, 20.542f, 9.125f, 21.125f)
                    curveTo(8.542f, 21.708f, 7.833f, 22f, 7f, 22f)
                    close()
                    moveTo(7f, 6f)
                    curveTo(7.283f, 6f, 7.521f, 5.904f, 7.713f, 5.713f)
                    curveTo(7.904f, 5.521f, 8f, 5.283f, 8f, 5f)
                    curveTo(8f, 4.717f, 7.904f, 4.479f, 7.713f, 4.287f)
                    curveTo(7.521f, 4.096f, 7.283f, 4f, 7f, 4f)
                    curveTo(6.717f, 4f, 6.479f, 4.096f, 6.287f, 4.287f)
                    curveTo(6.096f, 4.479f, 6f, 4.717f, 6f, 5f)
                    curveTo(6f, 5.283f, 6.096f, 5.521f, 6.287f, 5.713f)
                    curveTo(6.479f, 5.904f, 6.717f, 6f, 7f, 6f)
                    close()
                    moveTo(17f, 6f)
                    curveTo(17.283f, 6f, 17.521f, 5.904f, 17.712f, 5.713f)
                    curveTo(17.904f, 5.521f, 18f, 5.283f, 18f, 5f)
                    curveTo(18f, 4.717f, 17.904f, 4.479f, 17.712f, 4.287f)
                    curveTo(17.521f, 4.096f, 17.283f, 4f, 17f, 4f)
                    curveTo(16.717f, 4f, 16.479f, 4.096f, 16.288f, 4.287f)
                    curveTo(16.096f, 4.479f, 16f, 4.717f, 16f, 5f)
                    curveTo(16f, 5.283f, 16.096f, 5.521f, 16.288f, 5.713f)
                    curveTo(16.479f, 5.904f, 16.717f, 6f, 17f, 6f)
                    close()
                    moveTo(7f, 20f)
                    curveTo(7.283f, 20f, 7.521f, 19.904f, 7.713f, 19.712f)
                    curveTo(7.904f, 19.521f, 8f, 19.283f, 8f, 19f)
                    curveTo(8f, 18.717f, 7.904f, 18.479f, 7.713f, 18.288f)
                    curveTo(7.521f, 18.096f, 7.283f, 18f, 7f, 18f)
                    curveTo(6.717f, 18f, 6.479f, 18.096f, 6.287f, 18.288f)
                    curveTo(6.096f, 18.479f, 6f, 18.717f, 6f, 19f)
                    curveTo(6f, 19.283f, 6.096f, 19.521f, 6.287f, 19.712f)
                    curveTo(6.479f, 19.904f, 6.717f, 20f, 7f, 20f)
                    close()
                }
            }
        }.build()

        return _Port!!
    }

@Suppress("ObjectPropertyName")
private var _Port: ImageVector? = null
