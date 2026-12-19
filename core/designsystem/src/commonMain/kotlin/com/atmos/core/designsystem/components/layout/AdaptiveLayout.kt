package com.atmos.core.designsystem.All


import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class WindowSize { Compact, Medium, Expanded }

/** Picks a layout from the window width, so a narrow desktop window behaves like a phone. */
@Composable
fun AdaptiveLayout(
    modifier: Modifier = Modifier,
    content: @Composable (WindowSize) -> Unit
) {
    BoxWithConstraints(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        val windowSize = when {
            maxWidth < 600.dp -> WindowSize.Compact   // phone
            maxWidth < 840.dp -> WindowSize.Medium    // tablet, small window
            else -> WindowSize.Expanded               // desktop, web
        }
        content(windowSize)
    }
}