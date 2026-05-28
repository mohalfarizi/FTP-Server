package com.eji1406.ftpserver.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import com.eji1406.ftpserver.ui.config.UIConfig

@Composable
fun UIConfig.ButtonSimple(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colors: ButtonColors = cl.button,
    shape: Shape = sh.button,
    padding: PaddingValues = dm.buttonPad,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit
) {
    Button(
        onClick,
        modifier,
        enabled,
        colors = colors,
        shape = shape,
        contentPadding = padding,
        content = content
    )
}

@Composable
fun UIConfig.ButtonSimpleOutlined(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    colors: ButtonColors = if (isError) cl.buttonOutlinedError else cl.buttonOutlined,
    shape: Shape = sh.button,
    padding: PaddingValues = dm.buttonPad,
    border: BorderStroke = if (isError) cl.buttonBorderError else cl.buttonBorder,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit
) {
    Button(
        onClick,
        modifier,
        enabled,
        colors = colors,
        shape = shape,
        contentPadding = padding,
        border = border,
        content = content
    )
}