package theme

import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.text.font.FontFamily

private val LightColors = lightColorScheme(
    primary = AppColors.Accent,
    onPrimary = AppColors.OnAccent,
    secondary = AppColors.AccentHover,
    onSecondary = AppColors.OnAccent,
    background = AppColors.Background,
    onBackground = AppColors.TextPrimary,
    surface = AppColors.Background,
    onSurface = AppColors.TextPrimary,
    surfaceVariant = AppColors.BackgroundBand,
    onSurfaceVariant = AppColors.TextSecondary,
    outline = AppColors.Border,
    outlineVariant = AppColors.BorderStrong
)

private val SelectionColors = TextSelectionColors(
    handleColor = AppColors.Accent,
    backgroundColor = AppColors.AccentTint
)

/** Convenient accessors for the portfolio's design tokens inside composables. */
object AppTheme {
    val type: AppTypography
        @Composable get() = LocalAppTypography.current

    val windowSize: WindowSize
        @Composable get() = LocalWindowSize.current
}

@Composable
fun PortfolioTheme(
    fontFamily: FontFamily,
    windowSize: WindowSize,
    content: @Composable () -> Unit
) {
    val typography = remember(fontFamily, windowSize) { AppTypography(fontFamily, windowSize) }
    MaterialTheme(colorScheme = LightColors) {
        CompositionLocalProvider(
            LocalAppTypography provides typography,
            LocalWindowSize provides windowSize,
            LocalTextStyle provides typography.body,
            LocalContentColor provides AppColors.TextPrimary,
            LocalTextSelectionColors provides SelectionColors,
            content = content
        )
    }
}
