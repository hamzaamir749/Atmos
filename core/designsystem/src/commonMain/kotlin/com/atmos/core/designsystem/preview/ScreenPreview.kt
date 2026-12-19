package com.atmos.core.designsystem.preview


import androidx.compose.runtime.Composable
import com.atmos.core.designsystem.theme.AtmosTheme

@Composable
fun PreviewTheme(
    isDark: Boolean,
    content: @Composable () -> Unit
) {
    AtmosTheme(
        darkTheme = isDark,
        content = content
    )
}