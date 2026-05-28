package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.VisibilityOff: ImageVector
    get() {
        if (_VisibilityOff != null) {
            return _VisibilityOff!!
        }
        _VisibilityOff = ImageVector.Builder(
            name = "VisibilityOff",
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
                    moveTo(16.1f, 13.3f)
                    lineTo(14.65f, 11.85f)
                    curveTo(14.8f, 11.067f, 14.575f, 10.333f, 13.975f, 9.65f)
                    curveTo(13.375f, 8.967f, 12.6f, 8.7f, 11.65f, 8.85f)
                    lineTo(10.2f, 7.4f)
                    curveTo(10.483f, 7.267f, 10.771f, 7.167f, 11.063f, 7.1f)
                    curveTo(11.354f, 7.033f, 11.667f, 7f, 12f, 7f)
                    curveTo(13.25f, 7f, 14.313f, 7.438f, 15.188f, 8.313f)
                    curveTo(16.063f, 9.188f, 16.5f, 10.25f, 16.5f, 11.5f)
                    curveTo(16.5f, 11.833f, 16.467f, 12.146f, 16.4f, 12.438f)
                    curveTo(16.333f, 12.729f, 16.233f, 13.017f, 16.1f, 13.3f)
                    close()
                    moveTo(19.3f, 16.45f)
                    lineTo(17.85f, 15.05f)
                    curveTo(18.483f, 14.567f, 19.046f, 14.038f, 19.538f, 13.463f)
                    curveTo(20.029f, 12.888f, 20.45f, 12.233f, 20.8f, 11.5f)
                    curveTo(19.967f, 9.817f, 18.771f, 8.479f, 17.212f, 7.488f)
                    curveTo(15.654f, 6.496f, 13.917f, 6f, 12f, 6f)
                    curveTo(11.517f, 6f, 11.042f, 6.033f, 10.575f, 6.1f)
                    curveTo(10.108f, 6.167f, 9.65f, 6.267f, 9.2f, 6.4f)
                    lineTo(7.65f, 4.85f)
                    curveTo(8.333f, 4.567f, 9.033f, 4.354f, 9.75f, 4.213f)
                    curveTo(10.467f, 4.071f, 11.217f, 4f, 12f, 4f)
                    curveTo(14.517f, 4f, 16.758f, 4.696f, 18.725f, 6.088f)
                    curveTo(20.692f, 7.479f, 22.117f, 9.283f, 23f, 11.5f)
                    curveTo(22.617f, 12.483f, 22.112f, 13.396f, 21.487f, 14.238f)
                    curveTo(20.862f, 15.079f, 20.133f, 15.817f, 19.3f, 16.45f)
                    close()
                    moveTo(19.8f, 22.6f)
                    lineTo(15.6f, 18.45f)
                    curveTo(15.017f, 18.633f, 14.429f, 18.771f, 13.837f, 18.863f)
                    curveTo(13.246f, 18.954f, 12.633f, 19f, 12f, 19f)
                    curveTo(9.483f, 19f, 7.242f, 18.304f, 5.275f, 16.913f)
                    curveTo(3.308f, 15.521f, 1.883f, 13.717f, 1f, 11.5f)
                    curveTo(1.35f, 10.617f, 1.792f, 9.796f, 2.325f, 9.038f)
                    curveTo(2.858f, 8.279f, 3.467f, 7.6f, 4.15f, 7f)
                    lineTo(1.4f, 4.2f)
                    lineTo(2.8f, 2.8f)
                    lineTo(21.2f, 21.2f)
                    lineTo(19.8f, 22.6f)
                    close()
                    moveTo(5.55f, 8.4f)
                    curveTo(5.067f, 8.833f, 4.625f, 9.308f, 4.225f, 9.825f)
                    curveTo(3.825f, 10.342f, 3.483f, 10.9f, 3.2f, 11.5f)
                    curveTo(4.033f, 13.183f, 5.229f, 14.521f, 6.787f, 15.513f)
                    curveTo(8.346f, 16.504f, 10.083f, 17f, 12f, 17f)
                    curveTo(12.333f, 17f, 12.658f, 16.979f, 12.975f, 16.938f)
                    curveTo(13.292f, 16.896f, 13.617f, 16.85f, 13.95f, 16.8f)
                    lineTo(13.05f, 15.85f)
                    curveTo(12.867f, 15.9f, 12.692f, 15.938f, 12.525f, 15.963f)
                    curveTo(12.358f, 15.988f, 12.183f, 16f, 12f, 16f)
                    curveTo(10.75f, 16f, 9.688f, 15.563f, 8.813f, 14.688f)
                    curveTo(7.938f, 13.813f, 7.5f, 12.75f, 7.5f, 11.5f)
                    curveTo(7.5f, 11.317f, 7.512f, 11.142f, 7.537f, 10.975f)
                    curveTo(7.563f, 10.808f, 7.6f, 10.633f, 7.65f, 10.45f)
                    lineTo(5.55f, 8.4f)
                    close()
                }
            }
        }.build()

        return _VisibilityOff!!
    }

@Suppress("ObjectPropertyName")
private var _VisibilityOff: ImageVector? = null
