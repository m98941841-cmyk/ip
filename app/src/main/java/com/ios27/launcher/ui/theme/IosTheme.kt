package com.ios27.launcher.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// iOS San Francisco style colors
val IosBlue = Color(0xFF007AFF)
val IosGreen = Color(0xFF34C759)
val IosIndigo = Color(0xFF5856D6)
val IosOrange = Color(0xFFFF9500)
val IosPink = Color(0xFFFF2D55)
val IosPurple = Color(0xFFAF52DE)
val IosRed = Color(0xFFFF3B30)
val IosTeal = Color(0xFF5AC8FA)
val IosYellow = Color(0xFFFFCC00)

val IosGray1 = Color(0xFF8E8E93)
val IosGray2 = Color(0xFFAEAEB2)
val IosGray3 = Color(0xFFC7C7CC)
val IosGray4 = Color(0xFFD1D1D6)
val IosGray5 = Color(0xFFE5E5EA)
val IosGray6 = Color(0xFFF2F2F7)

val GlassLightBg = Color(0xCCFFFFFF)
val GlassDarkBg = Color(0xB31C1C1E)
val GlassCardLight = Color(0x99FFFFFF)
val GlassCardDark = Color(0x802C2C2E)

val IosSquircleShape = RoundedCornerShape(22.dp)
val IosWidgetShape = RoundedCornerShape(26.dp)
val IosCardShape = RoundedCornerShape(16.dp)

private val DarkColorScheme = darkColorScheme(
    primary = IosBlue,
    secondary = IosIndigo,
    tertiary = IosTeal,
    background = Color(0xFF000000),
    surface = Color(0xFF1C1C1E),
    onBackground = Color.White,
    onSurface = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = IosBlue,
    secondary = IosIndigo,
    tertiary = IosTeal,
    background = Color(0xFFF2F2F7),
    surface = Color.White,
    onBackground = Color.Black,
    onSurface = Color.Black
)

@Composable
fun Ios27LauncherTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(
            titleLarge = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                letterSpacing = 0.sp
            ),
            titleMedium = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.SemiBold,
                fontSize = 17.sp,
                letterSpacing = (-0.4).sp
            ),
            bodyLarge = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                letterSpacing = (-0.3).sp
            ),
            bodyMedium = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.Normal,
                fontSize = 14.sp,
                letterSpacing = (-0.2).sp
            ),
            labelSmall = TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.Medium,
                fontSize = 11.sp,
                letterSpacing = 0.sp
            )
        ),
        content = content
    )
}
