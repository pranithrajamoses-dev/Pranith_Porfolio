package theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Spacing scale (dp): 4, 8, 12, 16, 24, 32, 48, 64, 96. */
object Spacing {
    val xxs: Dp = 4.dp
    val xs: Dp = 8.dp
    val sm: Dp = 12.dp
    val md: Dp = 16.dp
    val lg: Dp = 24.dp
    val xl: Dp = 32.dp
    val xxl: Dp = 48.dp
    val xxxl: Dp = 64.dp
    val huge: Dp = 96.dp
}

object Radii {
    val tag: Dp = 6.dp
    val button: Dp = 8.dp
    val panel: Dp = 12.dp
}

object Dimensions {
    val containerMaxWidth: Dp = 1120.dp
    val navBarHeight: Dp = 72.dp
    val minTouchTarget: Dp = 44.dp
}

/**
 * Window size classes: compact < 600 dp, medium 600–1023 dp, expanded ≥ 1024 dp.
 * The navigation collapses into a menu below the expanded breakpoint.
 */
enum class WindowSize {
    Compact,
    Medium,
    Expanded;

    val gutter: Dp
        get() = when (this) {
            Compact -> 20.dp
            Medium -> 24.dp
            Expanded -> 32.dp
        }

    val sectionPadding: Dp
        get() = when (this) {
            Compact -> 64.dp
            Medium -> 80.dp
            Expanded -> 96.dp
        }

    companion object {
        fun fromWidth(width: Dp): WindowSize = when {
            width < 600.dp -> Compact
            width < 1024.dp -> Medium
            else -> Expanded
        }
    }
}

val LocalWindowSize = staticCompositionLocalOf { WindowSize.Expanded }
