package com.eji1406.ftpserver.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

val AppIcons.Verified: ImageVector
    get() {
        if (_Verified != null) {
            return _Verified!!
        }
        _Verified = ImageVector.Builder(
            name = "Verified",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 960f,
            viewportHeight = 960f
        ).apply {
            path(fill = SolidColor(Color(0xFF1F1F1F))) {
                moveToRelative(438f, 522.62f)
                lineToRelative(-63.69f, -63.7f)
                quadToRelative(-8.93f, -8.92f, -20.89f, -9.11f)
                quadToRelative(-11.96f, -0.19f, -21.27f, 9.11f)
                quadToRelative(-9.3f, 9.31f, -9.3f, 21.39f)
                quadToRelative(0f, 12.07f, 9.3f, 21.38f)
                lineToRelative(80.54f, 81.16f)
                quadToRelative(10.85f, 10.84f, 25.31f, 10.84f)
                quadToRelative(14.46f, 0f, 25.31f, -10.84f)
                lineToRelative(165.77f, -165.77f)
                quadToRelative(8.92f, -8.93f, 9.11f, -21.2f)
                quadToRelative(0.19f, -12.26f, -9.11f, -21.57f)
                quadToRelative(-9.31f, -9.31f, -21.39f, -9.31f)
                quadToRelative(-12.07f, 0f, -21.38f, 9.31f)
                lineTo(438f, 522.62f)
                close()
                moveTo(467.77f, 853.84f)
                quadToRelative(-6f, -1f, -11.62f, -3f)
                quadToRelative(-126.53f, -45f, -201.34f, -159.57f)
                quadTo(180f, 576.69f, 180f, 444f)
                verticalLineToRelative(-180.15f)
                quadToRelative(0f, -22.7f, 13.16f, -40.96f)
                quadToRelative(13.15f, -18.27f, 33.84f, -26.5f)
                lineToRelative(227.69f, -85f)
                quadToRelative(12.85f, -4.62f, 25.31f, -4.62f)
                quadToRelative(12.46f, 0f, 25.31f, 4.62f)
                lineToRelative(227.69f, 85f)
                quadToRelative(20.69f, 8.23f, 33.84f, 26.5f)
                quadTo(780f, 241.15f, 780f, 263.85f)
                lineTo(780f, 444f)
                quadToRelative(0f, 132.69f, -74.81f, 247.27f)
                quadToRelative(-74.81f, 114.57f, -201.34f, 159.57f)
                quadToRelative(-5.62f, 2f, -11.62f, 3f)
                quadToRelative(-6f, 1f, -12.23f, 1f)
                reflectiveQuadToRelative(-12.23f, -1f)
                close()
                moveTo(480f, 796f)
                quadToRelative(104f, -33f, 172f, -132f)
                reflectiveQuadToRelative(68f, -220f)
                verticalLineToRelative(-180.54f)
                quadToRelative(0f, -3.84f, -2.12f, -6.92f)
                quadToRelative(-2.11f, -3.08f, -5.96f, -4.62f)
                lineToRelative(-227.69f, -85f)
                quadToRelative(-1.92f, -0.77f, -4.23f, -0.77f)
                quadToRelative(-2.31f, 0f, -4.23f, 0.77f)
                lineToRelative(-227.69f, 85f)
                quadToRelative(-3.85f, 1.54f, -5.96f, 4.62f)
                quadToRelative(-2.12f, 3.08f, -2.12f, 6.92f)
                lineTo(240f, 444f)
                quadToRelative(0f, 121f, 68f, 220f)
                reflectiveQuadToRelative(172f, 132f)
                close()
                moveTo(480f, 480.77f)
                close()
            }
        }.build()

        return _Verified!!
    }

@Suppress("ObjectPropertyName")
private var _Verified: ImageVector? = null
