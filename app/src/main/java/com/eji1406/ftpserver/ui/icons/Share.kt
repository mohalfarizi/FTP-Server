package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.Share: ImageVector
    get() {
        if (_Share != null) {
            return _Share!!
        }
        _Share = ImageVector.Builder(
            name = "Share",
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
                    moveTo(17f, 22f)
                    curveTo(16.167f, 22f, 15.458f, 21.708f, 14.875f, 21.125f)
                    curveTo(14.292f, 20.542f, 14f, 19.833f, 14f, 19f)
                    curveTo(14f, 18.9f, 14.025f, 18.667f, 14.075f, 18.3f)
                    lineTo(7.05f, 14.2f)
                    curveTo(6.783f, 14.45f, 6.475f, 14.646f, 6.125f, 14.788f)
                    curveTo(5.775f, 14.929f, 5.4f, 15f, 5f, 15f)
                    curveTo(4.167f, 15f, 3.458f, 14.708f, 2.875f, 14.125f)
                    curveTo(2.292f, 13.542f, 2f, 12.833f, 2f, 12f)
                    curveTo(2f, 11.167f, 2.292f, 10.458f, 2.875f, 9.875f)
                    curveTo(3.458f, 9.292f, 4.167f, 9f, 5f, 9f)
                    curveTo(5.4f, 9f, 5.775f, 9.071f, 6.125f, 9.212f)
                    curveTo(6.475f, 9.354f, 6.783f, 9.55f, 7.05f, 9.8f)
                    lineTo(14.075f, 5.7f)
                    curveTo(14.042f, 5.583f, 14.021f, 5.471f, 14.012f, 5.363f)
                    curveTo(14.004f, 5.254f, 14f, 5.133f, 14f, 5f)
                    curveTo(14f, 4.167f, 14.292f, 3.458f, 14.875f, 2.875f)
                    curveTo(15.458f, 2.292f, 16.167f, 2f, 17f, 2f)
                    curveTo(17.833f, 2f, 18.542f, 2.292f, 19.125f, 2.875f)
                    curveTo(19.708f, 3.458f, 20f, 4.167f, 20f, 5f)
                    curveTo(20f, 5.833f, 19.708f, 6.542f, 19.125f, 7.125f)
                    curveTo(18.542f, 7.708f, 17.833f, 8f, 17f, 8f)
                    curveTo(16.6f, 8f, 16.225f, 7.929f, 15.875f, 7.787f)
                    curveTo(15.525f, 7.646f, 15.217f, 7.45f, 14.95f, 7.2f)
                    lineTo(7.925f, 11.3f)
                    curveTo(7.958f, 11.417f, 7.979f, 11.529f, 7.988f, 11.637f)
                    curveTo(7.996f, 11.746f, 8f, 11.867f, 8f, 12f)
                    curveTo(8f, 12.133f, 7.996f, 12.254f, 7.988f, 12.363f)
                    curveTo(7.979f, 12.471f, 7.958f, 12.583f, 7.925f, 12.7f)
                    lineTo(14.95f, 16.8f)
                    curveTo(15.217f, 16.55f, 15.525f, 16.354f, 15.875f, 16.212f)
                    curveTo(16.225f, 16.071f, 16.6f, 16f, 17f, 16f)
                    curveTo(17.833f, 16f, 18.542f, 16.292f, 19.125f, 16.875f)
                    curveTo(19.708f, 17.458f, 20f, 18.167f, 20f, 19f)
                    curveTo(20f, 19.833f, 19.708f, 20.542f, 19.125f, 21.125f)
                    curveTo(18.542f, 21.708f, 17.833f, 22f, 17f, 22f)
                    close()
                    moveTo(17f, 20f)
                    curveTo(17.283f, 20f, 17.521f, 19.904f, 17.712f, 19.712f)
                    curveTo(17.904f, 19.521f, 18f, 19.283f, 18f, 19f)
                    curveTo(18f, 18.717f, 17.904f, 18.479f, 17.712f, 18.288f)
                    curveTo(17.521f, 18.096f, 17.283f, 18f, 17f, 18f)
                    curveTo(16.717f, 18f, 16.479f, 18.096f, 16.288f, 18.288f)
                    curveTo(16.096f, 18.479f, 16f, 18.717f, 16f, 19f)
                    curveTo(16f, 19.283f, 16.096f, 19.521f, 16.288f, 19.712f)
                    curveTo(16.479f, 19.904f, 16.717f, 20f, 17f, 20f)
                    close()
                    moveTo(5f, 13f)
                    curveTo(5.283f, 13f, 5.521f, 12.904f, 5.713f, 12.712f)
                    curveTo(5.904f, 12.521f, 6f, 12.283f, 6f, 12f)
                    curveTo(6f, 11.717f, 5.904f, 11.479f, 5.713f, 11.288f)
                    curveTo(5.521f, 11.096f, 5.283f, 11f, 5f, 11f)
                    curveTo(4.717f, 11f, 4.479f, 11.096f, 4.287f, 11.288f)
                    curveTo(4.096f, 11.479f, 4f, 11.717f, 4f, 12f)
                    curveTo(4f, 12.283f, 4.096f, 12.521f, 4.287f, 12.712f)
                    curveTo(4.479f, 12.904f, 4.717f, 13f, 5f, 13f)
                    close()
                    moveTo(17.712f, 5.713f)
                    curveTo(17.904f, 5.521f, 18f, 5.283f, 18f, 5f)
                    curveTo(18f, 4.717f, 17.904f, 4.479f, 17.712f, 4.287f)
                    curveTo(17.521f, 4.096f, 17.283f, 4f, 17f, 4f)
                    curveTo(16.717f, 4f, 16.479f, 4.096f, 16.288f, 4.287f)
                    curveTo(16.096f, 4.479f, 16f, 4.717f, 16f, 5f)
                    curveTo(16f, 5.283f, 16.096f, 5.521f, 16.288f, 5.713f)
                    curveTo(16.479f, 5.904f, 16.717f, 6f, 17f, 6f)
                    curveTo(17.283f, 6f, 17.521f, 5.904f, 17.712f, 5.713f)
                    close()
                }
            }
        }.build()

        return _Share!!
    }

@Suppress("ObjectPropertyName")
private var _Share: ImageVector? = null
