package components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import theme.AppColors
import theme.AppTheme
import theme.Radii

enum class ButtonVariant { Primary, Secondary, Text }

enum class ButtonSize(val height: Dp, val horizontalPadding: Dp, val iconSize: Dp) {
    Large(48.dp, 22.dp, 18.dp),
    Medium(40.dp, 16.dp, 16.dp)
}

private const val COLOR_TRANSITION_MS = 150

@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: ButtonVariant = ButtonVariant.Primary,
    size: ButtonSize = ButtonSize.Large,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    onClickLabel: String? = null,
    fillWidth: Boolean = false
) {
    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()
    val pressed by interactionSource.collectIsPressedAsState()
    val showFocusRing = rememberFocusRingVisible(interactionSource)
    val active = hovered || pressed

    val background by animateColorAsState(
        targetValue = when (variant) {
            ButtonVariant.Primary -> if (active) AppColors.AccentHover else AppColors.Accent
            ButtonVariant.Secondary -> if (active) AppColors.SurfaceHover else AppColors.Background
            ButtonVariant.Text -> Color.Transparent
        },
        animationSpec = tween(COLOR_TRANSITION_MS),
        label = "buttonBackground"
    )
    val borderColor by animateColorAsState(
        targetValue = when (variant) {
            ButtonVariant.Secondary -> if (active) AppColors.BorderHover else AppColors.BorderStrong
            else -> Color.Transparent
        },
        animationSpec = tween(COLOR_TRANSITION_MS),
        label = "buttonBorder"
    )
    val contentColor by animateColorAsState(
        targetValue = when (variant) {
            ButtonVariant.Primary -> AppColors.OnAccent
            ButtonVariant.Secondary -> AppColors.TextPrimary
            ButtonVariant.Text -> if (active) AppColors.AccentHover else AppColors.Accent
        },
        animationSpec = tween(COLOR_TRANSITION_MS),
        label = "buttonContent"
    )

    val shape = RoundedCornerShape(Radii.button)
    val horizontalPadding = if (variant == ButtonVariant.Text) 10.dp else size.horizontalPadding
    val textStyle = if (size == ButtonSize.Large) AppTheme.type.button else AppTheme.type.buttonSmall

    Row(
        modifier = modifier
            .focusRing(showFocusRing, Radii.button)
            .then(if (fillWidth) Modifier.fillMaxWidth() else Modifier)
            .height(size.height)
            .clip(shape)
            .background(background)
            .border(1.dp, borderColor, shape)
            .appClickable(interactionSource, onClickLabel = onClickLabel, onClick = onClick)
            .padding(horizontal = horizontalPadding),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (leadingIcon != null) {
            Icon(leadingIcon, contentDescription = null, tint = contentColor, modifier = Modifier.size(size.iconSize))
        }
        Text(text = text, style = textStyle, color = contentColor, maxLines = 1)
        if (trailingIcon != null) {
            Icon(trailingIcon, contentDescription = null, tint = contentColor, modifier = Modifier.size(size.iconSize))
        }
    }
}
