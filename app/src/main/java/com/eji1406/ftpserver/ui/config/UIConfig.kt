package com.eji1406.ftpserver.ui.config

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

class UIConfig(
    colorScheme: ColorScheme,
    styles: Typography,
    shapes: Shapes
) {
    val cl = Color1(colorScheme)
    val st = Style1(cl, styles)
    val sh = Shape1(shapes)
    val dm = Dimen1()
    val ot = Other1()

    @Composable
    fun Initialize() {}
}

val LocalUIConfig = compositionLocalOf<UIConfig> { error("no setup of UIConfig") }

class Color1(colors: ColorScheme) {
    val primary = colors.primary
    val primaryContainer = colors.primaryContainer
    val tertiaryContainer = colors.tertiaryContainer
    val errorContainer = colors.errorContainer
    val onContainer = colors.onPrimaryContainer
    val error = colors.error
    val onColor = colors.onPrimary
    // EXTENDED ##############################################
    val green = Color(0xFF73C565)
    val greenContainer = Color(0xFFE6FCE8)
    val greenContainerLow = Color(0xFFF4FDF4)
    val greenContent = Color(0xFF527A4A)
    val greenDivider = Color(0xFF749F6E)

    val greenChips = OutlineColors(greenContainer, greenContent, greenDivider)
    val yellowChips = OutlineColors(Color(0xFFFDFCE9), Color(0xFFAB8645), Color(0xFFF8E99C))
    val indigoChips = OutlineColors(Color(0xFFF1F6FF), Color(0xFF6D83E1), Color(0xFFC8DBFD))
    val grayChips = OutlineColors(Color(0xFFE5E5E5), Color(0xFF808080), Color(0xFFABABAB))
    val redChips = OutlineColors(colors.errorContainer, colors.error, colors.error.copy(0.6f))
    // GENERAL ###############################################
    val background = colors.background
    val container = colors.surfaceContainerLowest
    val iconContainer = colors.surfaceContainer
    val content = colors.onSurface
    val label = colors.outline
    val divider = colors.outlineVariant
    val icon = colors.outline.copy(0.8f)

    // BUTTON ################################################
    val button = ButtonColors(colors.primary, colors.onPrimary, colors.primary.copy(0.8f), colors.onPrimary)
    val buttonError = ButtonColors(colors.error, colors.onError, colors.error.copy(0.8f), colors.onError)
    val buttonOutlined = ButtonColors(Color.Transparent, colors.onSurface, Color.Transparent, colors.onSurface.copy(0.8f))
    val buttonOutlinedError = ButtonColors(colors.errorContainer, colors.error, colors.errorContainer.copy(0.8f), colors.error.copy(0.8f))
    val buttonBorder = BorderStroke(1.dp, colors.outlineVariant)
    val buttonBorderError = BorderStroke(1.dp, colors.error)

    // HOME SCREEN ###########################################
    val homeColorsStopped = HomeColors(colors.surfaceContainerLow, colors.outlineVariant, colors.surfaceContainerLow.copy(0.6f), content, divider)
    val homeColorsRunning = HomeColors(greenContainer, green, greenContainerLow, greenContent, greenDivider)
    fun homeServerColors(running: Boolean) = if (running) homeColorsRunning else homeColorsStopped

    // DIALOG UNSAVED COLORS #################################
    val dialogColor1 = colors.primaryContainer.copy(0.7f)
    val dialogColor2 = colors.primaryContainer.copy(0.4f)
    val dialogColor3 = colors.primaryContainer.copy(0.2f)

    // TOP BAR ###############################################
    val topBar = TopAppBarColors(container, background, content, content, content, label)
}

class Style1(colors: Color1, styles: Typography) {
    val content = styles.bodyLarge.copy(colors.content, fontWeight = FontWeight.Medium)
    val label = styles.labelLarge.copy(colors.label)
    val miniTitle = styles.titleMedium.copy(colors.content, fontWeight = FontWeight.Bold)
    val screenTitle = styles.titleLarge.copy(colors.content, fontWeight = FontWeight.Bold)
    val button = styles.titleMedium.copy(fontWeight = FontWeight.Bold)
    val textField = styles.bodyLarge.copy(colors.content, fontWeight = FontWeight.Medium)
    val textFieldPlaceHolder = styles.bodyLarge.copy(colors.label)
    val serverAddress = styles.titleLarge.copy(colors.content, fontWeight = FontWeight.Bold)
}

class Shape1(shapes: Shapes) {
    val circle = CircleShape
    val rect = RectangleShape
    val button = shapes.medium
    val textField = shapes.small
    val container = shapes.large
    val containerSmall = shapes.extraSmall
}

class Dimen1 {
    val containerPad = 20.dp
    val containerPadBIg = 30.dp
    val layoutPad = PaddingValues(20.dp, 1.dp)
    val buttonPad = PaddingValues(15.dp, 12.dp)
    val textFieldPad = PaddingValues(12.dp)
}

class Other1 {
    // TEXT FIELD ############################################
    val textFieldPasswordVisual = PasswordVisualTransformation()
    fun textFieldPasswordVisual(passwordVisible: Boolean) = if (passwordVisible) VisualTransformation.None else textFieldPasswordVisual
}