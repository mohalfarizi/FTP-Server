package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathData
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.CloseSmall: ImageVector
    get() {
        if (_CloseSmall != null) {
            return _CloseSmall!!
        }
        _CloseSmall = ImageVector.Builder(
            name = "CloseSmall",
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
                    moveTo(8.4f, 17f)
                    lineTo(7f, 15.6f)
                    lineTo(10.6f, 12f)
                    lineTo(7f, 8.425f)
                    lineTo(8.4f, 7.025f)
                    lineTo(12f, 10.625f)
                    lineTo(15.575f, 7.025f)
                    lineTo(16.975f, 8.425f)
                    lineTo(13.375f, 12f)
                    lineTo(16.975f, 15.6f)
                    lineTo(15.575f, 17f)
                    lineTo(12f, 13.4f)
                    lineTo(8.4f, 17f)
                    close()
                }
            }
        }.build()

        return _CloseSmall!!
    }

@Suppress("ObjectPropertyName")
private var _CloseSmall: ImageVector? = null
