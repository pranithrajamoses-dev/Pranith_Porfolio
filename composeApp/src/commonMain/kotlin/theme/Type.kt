package theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

/** Inter type scale from DESIGN_SPECIFICATION_V2 §2.2. Display and H2 sizes adapt to the window size. */
@Immutable
class AppTypography(
    private val fontFamily: FontFamily,
    private val windowSize: WindowSize
) {

    private fun style(
        size: Int,
        weight: FontWeight,
        lineHeight: Float,
        letterSpacing: Float = 0f
    ) = TextStyle(
        fontFamily = fontFamily,
        fontSize = size.sp,
        fontWeight = weight,
        lineHeight = lineHeight.em,
        letterSpacing = letterSpacing.em
    )

    private fun bySize(compact: Int, medium: Int, expanded: Int) = when (windowSize) {
        WindowSize.Compact -> compact
        WindowSize.Medium -> medium
        WindowSize.Expanded -> expanded
    }

    val display = style(bySize(38, 50, 64), FontWeight.Bold, 1.05f, -0.03f)
    val heroTitle = style(bySize(17, 19, 21), FontWeight.Medium, 1.4f)
    val h2 = style(bySize(28, 32, 36), FontWeight.SemiBold, 1.2f, -0.02f)
    val h2Small = style(bySize(26, 28, 32), FontWeight.SemiBold, 1.2f, -0.02f)
    val h3 = style(21, FontWeight.SemiBold, 1.35f)
    val projectTitle = style(bySize(20, 22, 22), FontWeight.SemiBold, 1.35f, -0.01f)
    val panelTitle = style(bySize(17, 19, 19), FontWeight.SemiBold, 1.4f)

    val lead = style(bySize(17, 18, 18), FontWeight.Normal, 1.7f)
    val bodyLarge = style(17, FontWeight.Normal, 1.65f)
    val body = style(16, FontWeight.Normal, 1.65f)
    val bodySmall = style(15, FontWeight.Normal, 1.6f)
    val small = style(14, FontWeight.Normal, 1.5f)

    val value = style(17, FontWeight.SemiBold, 1.4f)
    val strong = style(16, FontWeight.SemiBold, 1.45f)
    val strongSmall = style(15, FontWeight.SemiBold, 1.45f)
    val label = style(13, FontWeight.Medium, 1.4f)
    val eyebrow = style(13, FontWeight.SemiBold, 1.4f, 0.08f)
    val overline = style(12, FontWeight.SemiBold, 1.4f, 0.08f)

    val tag = style(14, FontWeight.Medium, 1.3f)
    val tagSmall = style(13, FontWeight.Medium, 1.3f)
    val pill = style(12, FontWeight.SemiBold, 1.3f)

    val button = style(16, FontWeight.SemiBold, 1.2f)
    val buttonSmall = style(15, FontWeight.SemiBold, 1.2f)
    val navLink = style(15, FontWeight.Medium, 1.2f)
    val navLinkActive = style(15, FontWeight.SemiBold, 1.2f)
    val brand = style(16, FontWeight.SemiBold, 1.2f, -0.01f)
    val monogram = style(13, FontWeight.Bold, 1.0f, 0.06f)
}

val LocalAppTypography = staticCompositionLocalOf<AppTypography> {
    error("AppTypography is not provided. Wrap content in PortfolioTheme.")
}
