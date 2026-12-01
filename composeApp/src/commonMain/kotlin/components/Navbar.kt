package components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import model.PortfolioData
import theme.BgBase
import theme.BgSurface
import theme.BorderActive
import theme.BorderSubtle
import theme.BrandPrimary
import theme.Corners
import theme.Spacing
import theme.TextPrimary
import theme.TextSecondary

@Composable
fun Navbar(
    onNavigateToSection: (String) -> Unit,
    modifier: Modifier = Modifier,
    isCompact: Boolean = false
) {
    var mobileMenuOpen by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(BgBase)
            .border(1.dp, BorderSubtle)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = if (isCompact) Spacing.md else Spacing.lg,
                    vertical = Spacing.sm
                ),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Brand / Monogram
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clip(RoundedCornerShape(Corners.button))
                    .pointerHoverIcon(PointerIcon.Hand)
                    .clickable(
                        role = Role.Button,
                        onClickLabel = "Scroll to top"
                    ) { onNavigateToSection("hero") }
                    .padding(end = Spacing.xs)
            ) {
                MonogramBadge(size = 38.dp)
                Spacer(modifier = Modifier.width(Spacing.sm))
                Column {
                    Text(
                        text = "Pranith Raja Moses",
                        color = TextPrimary,
                        fontSize = if (isCompact) 14.sp else 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Android Software Engineer",
                        color = TextSecondary,
                        fontSize = 11.sp
                    )
                }
            }

            if (!isCompact) {
                // Desktop Navigation Items
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(Spacing.md)
                ) {
                    PortfolioData.navItems.forEach { item ->
                        Text(
                            text = item.title,
                            color = TextSecondary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier
                                .clip(RoundedCornerShape(Corners.badge))
                                .pointerHoverIcon(PointerIcon.Hand)
                                .clickable(
                                    role = Role.Button,
                                    onClickLabel = "Navigate to ${item.title}"
                                ) { onNavigateToSection(item.targetSection) }
                                .padding(horizontal = Spacing.xs, vertical = Spacing.xxs)
                        )
                    }

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(Corners.button))
                            .background(BrandPrimary)
                            .pointerHoverIcon(PointerIcon.Hand)
                            .clickable(
                                role = Role.Button,
                                onClickLabel = "Navigate to Contact section"
                            ) { onNavigateToSection("contact") }
                            .padding(horizontal = Spacing.md, vertical = Spacing.xs)
                    ) {
                        Text(
                            text = "Get in Touch",
                            color = BgBase,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            } else {
                // Compact / Mobile Menu Button (>= 48dp touch height)
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clip(RoundedCornerShape(Corners.button))
                        .background(BgSurface)
                        .border(1.dp, BorderActive, RoundedCornerShape(Corners.button))
                        .pointerHoverIcon(PointerIcon.Hand)
                        .semantics {
                            contentDescription = if (mobileMenuOpen) "Close navigation menu" else "Open navigation menu"
                        }
                        .clickable(role = Role.Button) { mobileMenuOpen = !mobileMenuOpen }
                        .padding(horizontal = Spacing.md, vertical = Spacing.xs)
                ) {
                    Text(
                        text = if (mobileMenuOpen) "✕ Close" else "☰ Menu",
                        color = BrandPrimary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Mobile dropdown drawer
        if (isCompact && mobileMenuOpen) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BgSurface)
                    .border(1.dp, BorderSubtle)
                    .padding(horizontal = Spacing.md, vertical = Spacing.xs)
            ) {
                PortfolioData.navItems.forEach { item ->
                    Box(
                        contentAlignment = Alignment.CenterStart,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .clip(RoundedCornerShape(Corners.badge))
                            .pointerHoverIcon(PointerIcon.Hand)
                            .clickable(
                                role = Role.Button,
                                onClickLabel = "Navigate to ${item.title}"
                            ) {
                                mobileMenuOpen = false
                                onNavigateToSection(item.targetSection)
                            }
                            .padding(horizontal = Spacing.xs, vertical = Spacing.sm)
                    ) {
                        Text(
                            text = item.title,
                            color = TextPrimary,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}
