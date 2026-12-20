package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class VallimExtendedColors(
  val emeraldCta: Color,
  val onEmeraldCta: Color,
  val emeraldSoft: Color,
  val emeraldBorder: Color,
  val blueprintLine: Color,
  val steelAccent: Color,
  val safetyAmber: Color,
  val safetyAmberSoft: Color,
  val subtleDivider: Color,
)

private val LightExtendedColors = VallimExtendedColors(
  emeraldCta = EmeraldCta,
  onEmeraldCta = Color.White,
  emeraldSoft = EmeraldSoft,
  emeraldBorder = EmeraldSoftBorder,
  blueprintLine = BlueprintLine,
  steelAccent = SteelAccent,
  safetyAmber = SafetyAmber,
  safetyAmberSoft = SafetyAmberSoft,
  subtleDivider = HairlineOutline,
)

private val DarkExtendedColors = VallimExtendedColors(
  emeraldCta = NightEmeraldCta,
  onEmeraldCta = Color(0xFF062114),
  emeraldSoft = Color(0xFF103324),
  emeraldBorder = Color(0xFF215D42),
  blueprintLine = Color(0xFF1D3B4C),
  steelAccent = NightSteelPrimary,
  safetyAmber = Color(0xFFE5AE50),
  safetyAmberSoft = Color(0xFF332611),
  subtleDivider = NightOutline,
)

val LocalVallimColors = staticCompositionLocalOf { LightExtendedColors }

private val LightColorScheme = lightColorScheme(
  primary = SteelNavy,
  onPrimary = Color.White,
  primaryContainer = SteelMist,
  onPrimaryContainer = SteelNavyDeep,
  secondary = SteelAccent,
  onSecondary = Color.White,
  secondaryContainer = SteelMistSoft,
  onSecondaryContainer = InkPrimary,
  tertiary = EmeraldCta,
  onTertiary = Color.White,
  tertiaryContainer = EmeraldSoft,
  onTertiaryContainer = EmeraldCtaDark,
  background = PaperBackground,
  onBackground = InkPrimary,
  surface = PaperSurface,
  onSurface = InkPrimary,
  surfaceVariant = PaperSurfaceVariant,
  onSurfaceVariant = InkSecondary,
  outline = HairlineOutline,
  outlineVariant = Color(0xFFE6EDF3),
  error = ErrorRed,
  errorContainer = ErrorSoft,
)

private val DarkColorScheme = darkColorScheme(
  primary = NightSteelPrimary,
  onPrimary = SteelNavyDeep,
  primaryContainer = NightSteelContainer,
  onPrimaryContainer = NightInkPrimary,
  secondary = Color(0xFF8CB4C9),
  onSecondary = SteelNavyDeep,
  secondaryContainer = NightSurfaceElevated,
  onSecondaryContainer = NightInkPrimary,
  tertiary = NightEmeraldCta,
  onTertiary = Color(0xFF062114),
  tertiaryContainer = Color(0xFF103324),
  onTertiaryContainer = Color(0xFFB3F0D2),
  background = NightBackground,
  onBackground = NightInkPrimary,
  surface = NightSurface,
  onSurface = NightInkPrimary,
  surfaceVariant = NightSurfaceElevated,
  onSurfaceVariant = NightInkSecondary,
  outline = NightOutline,
  outlineVariant = Color(0xFF1F3543),
  error = Color(0xFFF2B8B5),
  errorContainer = Color(0xFF5C1E1A),
)

@Composable
fun VallimTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
  val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

  CompositionLocalProvider(LocalVallimColors provides extendedColors) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = VallimTypography,
      shapes = VallimShapes,
      content = content,
    )
  }
}

object VallimThemeTokens {
  val extended: VallimExtendedColors
    @Composable get() = LocalVallimColors.current
}
