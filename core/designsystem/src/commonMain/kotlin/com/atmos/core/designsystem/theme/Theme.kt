package com.atmos.core.designsystem.theme


import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf



val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }

val ColorScheme.extended: ExtendedColors
    @ReadOnlyComposable
    @Composable
    get() = LocalExtendedColors.current

val LightColorScheme = lightColorScheme(
    primary = Color(0xFF2563EB),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDBE1FF),
    onPrimaryContainer = Color(0xFF00174B),

    secondary = Color(0xFF00668A),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE3F3FF),
    onSecondaryContainer = Color(0xFF001E2C),

    tertiary = Color(0xFF0284C7),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFE0F2FE),
    onTertiaryContainer = Color(0xFF001E2C),

    background = Color(0xFFF5F7FA),
    onBackground = Color(0xFF101B2D),

    surface = Color(0xFFF5F7FA),
    onSurface = Color(0xFF101B2D),
    surfaceVariant = Color(0xFFEEF2F7),
    onSurfaceVariant = Color(0xFF475569),

    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFEEF2F7),
    surfaceContainer = Color(0xFFFFFFFF),
    surfaceContainerHigh = Color(0xFFE2E8F0),
    surfaceContainerHighest = Color(0xFFCBD5E1),

    outline = Color(0xFFCBD5E1),
    outlineVariant = Color(0xFFE2E8F0),

    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),

    inverseSurface = Color(0xFF101B2D),
    inverseOnSurface = Color(0xFFF1F5F9),
    inversePrimary = Color(0xFF60A5FA),
    scrim = Color(0xFF000000),
)

val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF70A3F3),
    onPrimary = Color(0xFF00174B),
    primaryContainer = Color(0xFF002A78),
    onPrimaryContainer = Color(0xFFDBE1FF),

    secondary = Color(0xFF38BDF8),
    onSecondary = Color(0xFF001E2C),
    secondaryContainer = Color(0xFF00354A),
    onSecondaryContainer = Color(0xFFC4E7FF),

    tertiary = Color(0xFF38BDF8),
    onTertiary = Color(0xFF001E2C),
    tertiaryContainer = Color(0xFF00354A),
    onTertiaryContainer = Color(0xFFC4E7FF),

    background = Color(0xFF0B1220),
    onBackground = Color(0xFFF1F5F9),

    surface = Color(0xFF0B1220),
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = Color(0xFF172235),
    onSurfaceVariant = Color(0xFF94A3B8),

    surfaceContainerLowest = Color(0xFF0B1220),
    surfaceContainerLow = Color(0xFF101B2D),
    surfaceContainer = Color(0xFF172235),
    surfaceContainerHigh = Color(0xFF1E2D45),
    surfaceContainerHighest = Color(0xFF263854),

    outline = Color(0xFF334155),
    outlineVariant = Color(0xFF1E293B),

    error = Color(0xFFFFB4AB),
    onError = Color(0xFF410002),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),

    inverseSurface = Color(0xFFF1F5F9),
    inverseOnSurface = Color(0xFF101B2D),
    inversePrimary = Color(0xFF2563EB),
    scrim = Color(0xFF000000),
)


@Immutable
data class ExtendedColors(
    // Button states
    val primaryHover: Color,
    val destructiveHover: Color,
    val destructiveSecondaryOutline: Color,
    val disabledOutline: Color,
    val disabledFill: Color,
    val successOutline: Color,
    val success: Color,
    val onSuccess: Color,
    val secondaryFill: Color,

    // Text variants
    val textPrimary: Color,
    val textTertiary: Color,
    val textSecondary: Color,
    val textPlaceholder: Color,
    val textDisabled: Color,

    val selectedContainer: Color,
    val onSelectedContainer: Color,
    val stepInactive: Color,

    // Hero card gradient
    val heroGradientStart: Color,
    val heroGradientEnd: Color,
    val heroOnSurface: Color,
    val heroAccent: Color,
)

val LightExtendedColors = ExtendedColors(
    // Button states
    primaryHover = Color(0xFF1D4ED8),
    destructiveHover = Color(0xFF93000A),
    destructiveSecondaryOutline = Color(0xFFBA1A1A),
    disabledOutline = Color(0xFFE2E8F0),
    disabledFill = Color(0xFFE2E8F0),
    successOutline = Color(0xFF15803D),
    success = Color(0xFF15803D),
    onSuccess = Color(0xFFFFFFFF),
    secondaryFill = Color(0xFFEEF2F7),
    selectedContainer = Color(0xFFDCE1FC),
    onSelectedContainer = Color(0xFF051648),
    stepInactive = Color(0xFFCDD5E0),

    // Text variants
    textPrimary = Color(0xFF121B2C),
    textSecondary = Color(0xFF4A5567),
    textTertiary = Color(0xFF64748B),
    textPlaceholder = Color(0xFF64748B),
    textDisabled = Color(0xFF94A3B8),
    // Hero card gradient
    heroGradientStart = Color(0xFF101B2D),
    heroGradientEnd = Color(0xFF17263D),
    heroOnSurface = Color(0xFFFFFFFF),
    heroAccent = Color(0xFFBAE6FD),
)

val DarkExtendedColors = ExtendedColors(
    // Button states
    primaryHover = Color(0xFF3B82F6),
    destructiveHover = Color(0xFFFF897D),
    destructiveSecondaryOutline = Color(0xFFFFB4AB),
    disabledOutline = Color(0xFF1E293B),
    disabledFill = Color(0xFF1E2D45),
    successOutline = Color(0xFF4ADE80),
    success = Color(0xFF4ADE80),
    onSuccess = Color(0xFF052E16),
    secondaryFill = Color(0xFF172235),
    selectedContainer = Color(0xFF0D2973),
    onSelectedContainer = Color(0xFFDCE1FC),
    stepInactive = Color(0xFF364153),

    // Text variants
    textPrimary = Color(0xFFF8FAFC),
    textSecondary = Color(0xFF97A2B6),
    textTertiary = Color(0xFF64748B),
    textPlaceholder = Color(0xFF64748B),
    textDisabled = Color(0xFF475569),

    // Hero card gradient
    heroGradientStart = Color(0xFF101B2D),
    heroGradientEnd = Color(0xFF17263D),
    heroOnSurface = Color(0xFFFFFFFF),
    heroAccent = Color(0xFFBAE6FD),
)



object AtmosWeatherColors {
    // Warning
    val LightWarning = Color(0xFFB45309)
    val LightOnWarning = Color(0xFFFFFFFF)
    val DarkWarning = Color(0xFFFBBF24)
    val DarkOnWarning = Color(0xFF451A03)

    // Meteorological Condition Accents
    val Sunny = Color(0xFFF59E0B)
    val Cloudy = Color(0xFF64748B)
    val Rain = Color(0xFF38BDF8)
    val Thunderstorm = Color(0xFF8B5CF6)
    val Snow = Color(0xFFBAE6FD)
    val ExtremeHeat = Color(0xFFEA580C)
    val ExtremeCold = Color(0xFF06B6D4)
}

