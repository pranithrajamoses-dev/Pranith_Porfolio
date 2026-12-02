package theme

import androidx.compose.ui.graphics.Color

/**
 * Light, neutral palette from docs/design/DESIGN_SPECIFICATION_V2.md §2.1.
 * Every text/background pair used on the site meets WCAG AA (≥ 4.5:1).
 */
object AppColors {
    val Background = Color(0xFFFFFFFF)
    val BackgroundBand = Color(0xFFF8FAFC)
    val TagFill = Color(0xFFF3F4F6)
    val SurfaceHover = Color(0xFFF9FAFB)

    val Border = Color(0xFFE5E7EB)
    val BorderStrong = Color(0xFFD1D5DB)
    val BorderHover = Color(0xFF9CA3AF)

    val TextPrimary = Color(0xFF111827)
    val TextSecondary = Color(0xFF4B5563)
    val TextMuted = Color(0xFF6B7280)
    val TagText = Color(0xFF374151)

    val Accent = Color(0xFF0369A1)
    val AccentHover = Color(0xFF075985)
    val AccentTint = Color(0xFFE0F2FE)
    val AccentTintSoft = Color(0xFFF0F9FF)
    val OnAccent = Color(0xFFFFFFFF)

    val Shadow = Color(0x0D111827)
    val Scrim = Color(0x29111827)
}
