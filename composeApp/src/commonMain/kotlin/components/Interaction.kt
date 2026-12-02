package components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import theme.AppColors
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.TimeSource

/**
 * Mirrors CSS `:focus-visible`: focus rings show after keyboard navigation and
 * hide again as soon as the visitor uses a pointer.
 */
@Stable
class FocusVisibility {
    var keyboardModality by mutableStateOf(false)
        private set

    private var lastPointerPress: TimeSource.Monotonic.ValueTimeMark? = null

    fun onPointerPress() {
        keyboardModality = false
        lastPointerPress = TimeSource.Monotonic.markNow()
    }

    fun onKeyboardNavigation() {
        keyboardModality = true
    }

    fun onFocusGained() {
        val lastPress = lastPointerPress
        if (lastPress == null || lastPress.elapsedNow() > 400.milliseconds) {
            keyboardModality = true
        }
    }
}

val LocalFocusVisibility = staticCompositionLocalOf { FocusVisibility() }

/** True while the element is focused and focus came from the keyboard. */
@Composable
fun rememberFocusRingVisible(interactionSource: InteractionSource): Boolean {
    val focused by interactionSource.collectIsFocusedAsState()
    val visibility = LocalFocusVisibility.current
    LaunchedEffect(focused) {
        if (focused) visibility.onFocusGained()
    }
    return focused && visibility.keyboardModality
}

/** Click handling without ripples; hover, press and focus visuals are drawn by each component. */
fun Modifier.appClickable(
    interactionSource: MutableInteractionSource,
    onClickLabel: String? = null,
    role: Role = Role.Button,
    onClick: () -> Unit
): Modifier = this
    .pointerHoverIcon(PointerIcon.Hand)
    .clickable(
        interactionSource = interactionSource,
        indication = null,
        role = role,
        onClickLabel = onClickLabel,
        onClick = onClick
    )

/** A 2 dp accent ring drawn [offset] outside the element's bounds. Apply before any clip. */
fun Modifier.focusRing(
    visible: Boolean,
    cornerRadius: Dp,
    color: Color = AppColors.Accent,
    offset: Dp = 3.dp
): Modifier = drawWithContent {
    drawContent()
    if (visible) {
        val inset = offset.toPx()
        val strokeWidth = 2.dp.toPx()
        drawRoundRect(
            color = color,
            topLeft = Offset(-inset, -inset),
            size = Size(size.width + inset * 2, size.height + inset * 2),
            cornerRadius = CornerRadius(cornerRadius.toPx() + inset),
            style = Stroke(width = strokeWidth)
        )
    }
}
