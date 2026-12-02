package components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import model.NavItem
import model.PortfolioData
import theme.AppColors
import theme.AppTheme
import theme.Dimensions
import theme.Radii
import theme.WindowSize

private const val CONTACT_SECTION = "contact"

/** Sticky top bar: monogram and name, section links with an active state, and a Contact button. */
@Composable
fun NavBar(
    activeSection: String,
    menuOpen: Boolean,
    onToggleMenu: () -> Unit,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val windowSize = AppTheme.windowSize
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(Dimensions.navBarHeight)
            .background(AppColors.Background)
            .hairlines(bottom = true),
        contentAlignment = Alignment.Center
    ) {
        ContentColumn(modifier = Modifier.fillMaxHeight()) {
            Row(
                modifier = Modifier.fillMaxWidth().fillMaxHeight(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Brand(onClick = { onNavigate("home") })
                if (windowSize == WindowSize.Expanded) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PortfolioData.navItems
                            .filter { it.targetSection != CONTACT_SECTION }
                            .forEach { item ->
                                NavLink(
                                    item = item,
                                    active = item.targetSection == activeSection,
                                    onClick = { onNavigate(item.targetSection) }
                                )
                            }
                        Spacer(Modifier.width(12.dp))
                        AppButton(
                            text = "Contact",
                            onClick = { onNavigate(CONTACT_SECTION) },
                            size = ButtonSize.Medium,
                            onClickLabel = "Go to the contact section"
                        )
                    }
                } else {
                    MenuButton(open = menuOpen, onClick = onToggleMenu)
                }
            }
        }
    }
}

/** Drop-down navigation for medium and compact windows. */
@Composable
fun MobileMenu(
    activeSection: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(AppColors.Background)
            .hairlines(bottom = true)
            .padding(top = 8.dp, bottom = 16.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        ContentColumn {
            PortfolioData.navItems
                .filter { it.targetSection != CONTACT_SECTION }
                .forEach { item ->
                    MobileMenuItem(
                        item = item,
                        active = item.targetSection == activeSection,
                        onClick = { onNavigate(item.targetSection) }
                    )
                }
            Spacer(Modifier.height(8.dp))
            AppButton(
                text = "Contact",
                onClick = { onNavigate(CONTACT_SECTION) },
                fillWidth = true,
                onClickLabel = "Go to the contact section"
            )
        }
    }
}

@Composable
private fun Brand(onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val showFocusRing = rememberFocusRingVisible(interactionSource)
    Row(
        modifier = Modifier
            .focusRing(showFocusRing, Radii.button)
            .clip(RoundedCornerShape(Radii.button))
            .appClickable(interactionSource, onClickLabel = "Scroll to top", onClick = onClick)
            .heightIn(min = Dimensions.minTouchTarget)
            .padding(end = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(Radii.button))
                .background(AppColors.TextPrimary),
            contentAlignment = Alignment.Center
        ) {
            Text("PRM", style = AppTheme.type.monogram, color = AppColors.OnAccent)
        }
        Text(PortfolioData.name, style = AppTheme.type.brand, color = AppColors.TextPrimary, maxLines = 1)
    }
}

@Composable
private fun NavLink(item: NavItem, active: Boolean, onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()
    val showFocusRing = rememberFocusRingVisible(interactionSource)
    val textColor by animateColorAsState(
        targetValue = when {
            active -> AppColors.Accent
            hovered -> AppColors.TextPrimary
            else -> AppColors.TextSecondary
        },
        animationSpec = tween(150),
        label = "navLinkText"
    )
    val background by animateColorAsState(
        targetValue = if (hovered && !active) AppColors.TagFill else Color.Transparent,
        animationSpec = tween(150),
        label = "navLinkBackground"
    )
    Box(
        modifier = Modifier
            .focusRing(showFocusRing, Radii.tag)
            .height(Dimensions.minTouchTarget)
            .clip(RoundedCornerShape(Radii.tag))
            .background(background)
            .drawBehind {
                if (active) {
                    val underline = 2.dp.toPx()
                    drawRect(
                        color = AppColors.Accent,
                        topLeft = Offset(0f, size.height - underline),
                        size = Size(size.width, underline)
                    )
                }
            }
            .appClickable(interactionSource, onClickLabel = "Go to ${item.title}", onClick = onClick)
            .semantics {
                selected = active
                if (active) stateDescription = "Current section"
            }
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = item.title,
            style = if (active) AppTheme.type.navLinkActive else AppTheme.type.navLink,
            color = textColor
        )
    }
}

@Composable
private fun MobileMenuItem(item: NavItem, active: Boolean, onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()
    val showFocusRing = rememberFocusRingVisible(interactionSource)
    val background = when {
        active -> AppColors.AccentTintSoft
        hovered -> AppColors.TagFill
        else -> Color.Transparent
    }
    Box(
        modifier = Modifier
            .focusRing(showFocusRing, Radii.button)
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(Radii.button))
            .background(background)
            .appClickable(interactionSource, onClickLabel = "Go to ${item.title}", onClick = onClick)
            .semantics {
                selected = active
                if (active) stateDescription = "Current section"
            }
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text = item.title,
            style = (if (active) AppTheme.type.navLinkActive else AppTheme.type.navLink)
                .copy(fontSize = AppTheme.type.strong.fontSize),
            color = if (active) AppColors.Accent else AppColors.TextPrimary
        )
    }
}

@Composable
private fun MenuButton(open: Boolean, onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()
    val showFocusRing = rememberFocusRingVisible(interactionSource)
    val shape = RoundedCornerShape(Radii.button)
    Box(
        modifier = Modifier
            .focusRing(showFocusRing, Radii.button)
            .size(Dimensions.minTouchTarget)
            .clip(shape)
            .background(if (hovered) AppColors.SurfaceHover else AppColors.Background)
            .border(1.dp, if (hovered) AppColors.BorderHover else AppColors.BorderStrong, shape)
            .appClickable(interactionSource, onClick = onClick)
            .semantics {
                contentDescription = if (open) "Close navigation menu" else "Open navigation menu"
            },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = if (open) AppIcons.Close else AppIcons.Menu,
            contentDescription = null,
            tint = AppColors.TextPrimary,
            modifier = Modifier.size(20.dp)
        )
    }
}
