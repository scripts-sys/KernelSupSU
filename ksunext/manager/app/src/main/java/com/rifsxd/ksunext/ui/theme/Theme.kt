package com.rifsxd.ksunext.ui.theme

import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.SwitchColors
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = SUPER_SU_GREEN,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF005227),
    onPrimaryContainer = Color(0xFFB9F6CA),
    inversePrimary = SUPER_SU_GREEN_BRIGHT,
    secondary = SUPER_SU_GREEN_BRIGHT,
    onSecondary = ON_GREEN,
    secondaryContainer = Color(0xFF14301F),
    onSecondaryContainer = Color(0xFFB9F6CA),
    tertiary = Color(0xFF69F0AE),
    onTertiary = ON_GREEN,
    tertiaryContainer = Color(0xFF1B3A28),
    onTertiaryContainer = Color(0xFFD7FFE8),
    background = Color(0xFF0D0D0D),
    onBackground = Color(0xFFFFFFFF),
    surface = Color(0xFF121212),
    onSurface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFF1E1E1E),
    onSurfaceVariant = Color(0xFFB0B0B0),
    surfaceTint = SUPER_SU_GREEN,
    inverseSurface = Color(0xFFF8F9FA),
    inverseOnSurface = Color(0xFF121212),
    error = Color(0xFFFF5252),
    onError = Color.White,
    errorContainer = Color(0xFF5C1A1A),
    onErrorContainer = Color(0xFFFFDAD6),
    outline = Color(0xFF2E2E2E),
    outlineVariant = Color(0xFF2A2A2A),
    scrim = Color(0xCC000000),
    surfaceBright = Color(0xFF2A2A2A),
    surfaceDim = Color(0xFF0D0D0D),
    surfaceContainerLowest = Color(0xFF0D0D0D),
    surfaceContainerLow = Color(0xFF161616),
    surfaceContainer = Color(0xFF1A1A1A),
    surfaceContainerHigh = Color(0xFF1E1E1E),
    surfaceContainerHighest = Color(0xFF242424),
)

private val LightColorScheme = lightColorScheme(
    primary = SUPER_SU_GREEN,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFC8F7D8),
    onPrimaryContainer = ON_GREEN,
    inversePrimary = Color(0xFF00A844),
    secondary = SUPER_SU_GREEN,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE6F7EC),
    onSecondaryContainer = ON_GREEN,
    tertiary = Color(0xFF00A844),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFD8F8E6),
    onTertiaryContainer = ON_GREEN,
    background = Color(0xFFF8F9FA),
    onBackground = Color(0xFF121212),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF121212),
    surfaceVariant = Color(0xFFF1F3F4),
    onSurfaceVariant = Color(0xFF5F6368),
    surfaceTint = SUPER_SU_GREEN,
    inverseSurface = Color(0xFF1A1A1A),
    inverseOnSurface = Color(0xFFF8F9FA),
    error = Color(0xFFD32F2F),
    onError = Color.White,
    errorContainer = Color(0xFFFFEDEA),
    onErrorContainer = Color(0xFF5C1A1A),
    outline = Color(0xFFE0E0E0),
    outlineVariant = Color(0xFFE0E0E0),
    scrim = Color(0x66000000),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceDim = Color(0xFFF1F3F4),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF8F9FA),
    surfaceContainer = Color(0xFFFFFFFF),
    surfaceContainerHigh = Color(0xFFFFFFFF),
    surfaceContainerHighest = Color(0xFFFFFFFF),
)

private val SuShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

internal val SuDarkColorScheme = DarkColorScheme
internal val SuLightColorScheme = LightColorScheme

fun Color.blend(other: Color, ratio: Float): Color {
    val inverse = 1f - ratio
    return Color(
        red = red * inverse + other.red * ratio,
        green = green * inverse + other.green * ratio,
        blue = blue * inverse + other.blue * ratio,
        alpha = alpha
    )
}

@Composable
fun suSwitchColors(): SwitchColors = SwitchDefaults.colors(
    checkedThumbColor = Color.White,
    checkedTrackColor = SUPER_SU_GREEN,
    checkedBorderColor = SUPER_SU_GREEN,
    checkedIconColor = SUPER_SU_GREEN,
    uncheckedThumbColor = MaterialTheme.colorScheme.onSurfaceVariant,
    uncheckedTrackColor = MaterialTheme.colorScheme.surfaceVariant,
    uncheckedBorderColor = MaterialTheme.colorScheme.outline,
    disabledCheckedThumbColor = Color.White.copy(alpha = 0.7f),
    disabledCheckedTrackColor = SUPER_SU_GREEN.copy(alpha = 0.38f),
    disabledUncheckedThumbColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.38f),
    disabledUncheckedTrackColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
)

@Composable
fun KernelSUTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Kept so existing call sites compile. Wallpaper tint stays off: SuperSU green is fixed.
    @Suppress("UNUSED_PARAMETER") dynamicColor: Boolean = false,
    amoledMode: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        amoledMode && darkTheme -> {
            DarkColorScheme.copy(
                background = AMOLED_BLACK,
                surface = AMOLED_BLACK,
                surfaceDim = AMOLED_BLACK,
                surfaceContainerLowest = AMOLED_BLACK,
                surfaceContainerLow = Color(0xFF0A0A0A),
                surfaceContainer = Color(0xFF101010),
                surfaceContainerHigh = Color(0xFF161616),
                surfaceContainerHighest = Color(0xFF1A1A1A),
                surfaceVariant = Color(0xFF1A1A1A),
            )
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    SystemBarStyle(
        darkMode = darkTheme
    )

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = SuShapes,
        content = content
    )
}

@Composable
private fun SystemBarStyle(
    darkMode: Boolean,
    statusBarScrim: Color = Color.Transparent,
    navigationBarScrim: Color = Color.Transparent,
) {
    val context = LocalContext.current
    val activity = context as ComponentActivity

    SideEffect {
        activity.enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                statusBarScrim.toArgb(),
                statusBarScrim.toArgb(),
            ) { darkMode },
            navigationBarStyle = when {
                darkMode -> SystemBarStyle.dark(
                    navigationBarScrim.toArgb()
                )

                else -> SystemBarStyle.light(
                    navigationBarScrim.toArgb(),
                    navigationBarScrim.toArgb(),
                )
            }
        )
    }
}
