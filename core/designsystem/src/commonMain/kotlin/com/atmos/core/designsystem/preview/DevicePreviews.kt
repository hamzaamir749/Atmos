package com.atmos.core.designsystem.preview

import androidx.compose.ui.tooling.preview.Preview

@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.BINARY)
@Preview(
    name = "Phone",
    group = "Light",
    widthDp = 390,
    heightDp = 844,
    showBackground = true
)
@Preview(
    name = "Tablet",
    group = "Light",
    widthDp = 700,
    heightDp = 1000,
    showBackground = true
)
@Preview(
    name = "Desktop",
    group = "Light",
    widthDp = 1280,
    heightDp = 1024,
    showBackground = true
)
@Preview(
    name = "Web",
    group = "Light",
    widthDp = 1920,
    heightDp = 1080,
    showBackground = true
)
annotation class LightDevicePreviews


@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.BINARY)
@Preview(
    name = "Phone",
    group = "Dark",
    widthDp = 390,
    heightDp = 844,
    showBackground = true
)
@Preview(
    name = "Tablet",
    group = "Dark",
    widthDp = 700,
    heightDp = 1000,
    showBackground = true
)
@Preview(
    name = "Desktop",
    group = "Dark",
    widthDp = 1280,
    heightDp = 1024,
    showBackground = true
)
@Preview(
    name = "Web",
    group = "Dark",
    widthDp = 1920,
    heightDp = 1080,
    showBackground = true
)
annotation class DarkDevicePreviews

