package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.QrCode: ImageVector
    get() {
        if (_QrCode != null) {
            return _QrCode!!
        }
        _QrCode = ImageVector.Builder(
            name = "QrCode",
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
                    moveTo(13f, 21f)
                    verticalLineTo(19f)
                    horizontalLineTo(15f)
                    verticalLineTo(21f)
                    horizontalLineTo(13f)
                    close()
                    moveTo(11f, 19f)
                    verticalLineTo(14f)
                    horizontalLineTo(13f)
                    verticalLineTo(19f)
                    horizontalLineTo(11f)
                    close()
                    moveTo(19f, 16f)
                    verticalLineTo(12f)
                    horizontalLineTo(21f)
                    verticalLineTo(16f)
                    horizontalLineTo(19f)
                    close()
                    moveTo(17f, 12f)
                    verticalLineTo(10f)
                    horizontalLineTo(19f)
                    verticalLineTo(12f)
                    horizontalLineTo(17f)
                    close()
                    moveTo(5f, 14f)
                    verticalLineTo(12f)
                    horizontalLineTo(7f)
                    verticalLineTo(14f)
                    horizontalLineTo(5f)
                    close()
                    moveTo(3f, 12f)
                    verticalLineTo(10f)
                    horizontalLineTo(5f)
                    verticalLineTo(12f)
                    horizontalLineTo(3f)
                    close()
                    moveTo(12f, 5f)
                    verticalLineTo(3f)
                    horizontalLineTo(14f)
                    verticalLineTo(5f)
                    horizontalLineTo(12f)
                    close()
                    moveTo(4.5f, 7.5f)
                    horizontalLineTo(7.5f)
                    verticalLineTo(4.5f)
                    horizontalLineTo(4.5f)
                    verticalLineTo(7.5f)
                    close()
                    moveTo(3f, 9f)
                    verticalLineTo(3f)
                    horizontalLineTo(9f)
                    verticalLineTo(9f)
                    horizontalLineTo(3f)
                    close()
                    moveTo(4.5f, 19.5f)
                    horizontalLineTo(7.5f)
                    verticalLineTo(16.5f)
                    horizontalLineTo(4.5f)
                    verticalLineTo(19.5f)
                    close()
                    moveTo(3f, 21f)
                    verticalLineTo(15f)
                    horizontalLineTo(9f)
                    verticalLineTo(21f)
                    horizontalLineTo(3f)
                    close()
                    moveTo(16.5f, 7.5f)
                    horizontalLineTo(19.5f)
                    verticalLineTo(4.5f)
                    horizontalLineTo(16.5f)
                    verticalLineTo(7.5f)
                    close()
                    moveTo(15f, 9f)
                    verticalLineTo(3f)
                    horizontalLineTo(21f)
                    verticalLineTo(9f)
                    horizontalLineTo(15f)
                    close()
                    moveTo(17f, 21f)
                    verticalLineTo(18f)
                    horizontalLineTo(15f)
                    verticalLineTo(16f)
                    horizontalLineTo(19f)
                    verticalLineTo(19f)
                    horizontalLineTo(21f)
                    verticalLineTo(21f)
                    horizontalLineTo(17f)
                    close()
                    moveTo(13f, 14f)
                    verticalLineTo(12f)
                    horizontalLineTo(17f)
                    verticalLineTo(14f)
                    horizontalLineTo(13f)
                    close()
                    moveTo(9f, 14f)
                    verticalLineTo(12f)
                    horizontalLineTo(7f)
                    verticalLineTo(10f)
                    horizontalLineTo(13f)
                    verticalLineTo(12f)
                    horizontalLineTo(11f)
                    verticalLineTo(14f)
                    horizontalLineTo(9f)
                    close()
                    moveTo(10f, 9f)
                    verticalLineTo(5f)
                    horizontalLineTo(12f)
                    verticalLineTo(7f)
                    horizontalLineTo(14f)
                    verticalLineTo(9f)
                    horizontalLineTo(10f)
                    close()
                    moveTo(5.25f, 6.75f)
                    verticalLineTo(5.25f)
                    horizontalLineTo(6.75f)
                    verticalLineTo(6.75f)
                    horizontalLineTo(5.25f)
                    close()
                    moveTo(5.25f, 18.75f)
                    verticalLineTo(17.25f)
                    horizontalLineTo(6.75f)
                    verticalLineTo(18.75f)
                    horizontalLineTo(5.25f)
                    close()
                    moveTo(17.25f, 6.75f)
                    verticalLineTo(5.25f)
                    horizontalLineTo(18.75f)
                    verticalLineTo(6.75f)
                    horizontalLineTo(17.25f)
                    close()
                }
            }
        }.build()

        return _QrCode!!
    }

@Suppress("ObjectPropertyName")
private var _QrCode: ImageVector? = null
