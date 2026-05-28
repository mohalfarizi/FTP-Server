package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.EditOff: ImageVector
    get() {
        if (_EditOff != null) {
            return _EditOff!!
        }
        _EditOff = ImageVector.Builder(
            name = "EditOff",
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
                    moveTo(15.55f, 12.675f)
                    lineTo(14.15f, 11.275f)
                    lineTo(16.2f, 9.225f)
                    lineTo(14.775f, 7.8f)
                    lineTo(12.725f, 9.85f)
                    lineTo(11.325f, 8.45f)
                    lineTo(16.2f, 3.575f)
                    curveTo(16.4f, 3.375f, 16.621f, 3.229f, 16.862f, 3.138f)
                    curveTo(17.104f, 3.046f, 17.358f, 3f, 17.625f, 3f)
                    curveTo(17.892f, 3f, 18.15f, 3.05f, 18.4f, 3.15f)
                    curveTo(18.65f, 3.25f, 18.867f, 3.4f, 19.05f, 3.6f)
                    lineTo(20.425f, 5f)
                    curveTo(20.625f, 5.183f, 20.771f, 5.4f, 20.862f, 5.65f)
                    curveTo(20.954f, 5.9f, 21f, 6.15f, 21f, 6.4f)
                    curveTo(21f, 6.667f, 20.954f, 6.921f, 20.862f, 7.163f)
                    curveTo(20.771f, 7.404f, 20.625f, 7.625f, 20.425f, 7.825f)
                    lineTo(15.55f, 12.675f)
                    close()
                    moveTo(5f, 19f)
                    horizontalLineTo(6.425f)
                    lineTo(11.3f, 14.125f)
                    lineTo(10.6f, 13.4f)
                    lineTo(9.875f, 12.7f)
                    lineTo(5f, 17.575f)
                    verticalLineTo(19f)
                    close()
                    moveTo(19.8f, 22.6f)
                    lineTo(12.725f, 15.55f)
                    lineTo(7.25f, 21f)
                    horizontalLineTo(3f)
                    verticalLineTo(16.775f)
                    lineTo(8.475f, 11.3f)
                    lineTo(1.4f, 4.2f)
                    lineTo(2.825f, 2.775f)
                    lineTo(21.225f, 21.175f)
                    lineTo(19.8f, 22.6f)
                    close()
                    moveTo(10.6f, 13.4f)
                    lineTo(9.875f, 12.7f)
                    lineTo(11.3f, 14.125f)
                    lineTo(10.6f, 13.4f)
                    close()
                }
            }
        }.build()

        return _EditOff!!
    }

@Suppress("ObjectPropertyName")
private var _EditOff: ImageVector? = null
