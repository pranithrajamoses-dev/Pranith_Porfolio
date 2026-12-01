package sections

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import components.SectionHeader
import theme.BgBase
import theme.BgElevated
import theme.BgSurface
import theme.BorderSubtle
import theme.BrandPrimary
import theme.BrandSecondary
import theme.Corners
import theme.Spacing
import theme.TextPrimary
import theme.TextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ResumeContactSection(
    onDownloadResume: () -> Unit,
    onOpenUrl: (String) -> Unit,
    onResumePositioned: (Modifier) -> Modifier = { it },
    onContactPositioned: (Modifier) -> Modifier = { it },
    modifier: Modifier = Modifier,
    isCompact: Boolean = false
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = if (isCompact) Spacing.xl else Spacing.xxl)
    ) {
        // Resume Section
        Column(modifier = onResumePositioned(Modifier.fillMaxWidth())) {
            SectionHeader(
                eyebrow = "Verified Credentials",
                title = "Resume & Education",
                subtitle = "Verified background in Electronics and Communication Engineering from Anna University (79.50% grade)."
            )

            Spacer(modifier = Modifier.height(Spacing.lg))

            // Resume Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(Corners.card))
                    .background(BgSurface)
                    .border(1.dp, BorderSubtle, RoundedCornerShape(Corners.card))
                    .padding(if (isCompact) Spacing.md else Spacing.xl)
            ) {
                Column {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalArrangement = Arrangement.spacedBy(Spacing.md)
                    ) {
                        Column {
                            Text(
                                text = "Pranith-Android-Engineer-Resume.pdf",
                                color = TextPrimary,
                                fontSize = if (isCompact) 14.sp else 17.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Standard PDF Format • ~183 KB • Public Verified Profile",
                                color = TextSecondary,
                                fontSize = 13.sp
                            )
                        }

                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(Corners.button))
                                .background(BrandPrimary)
                                .pointerHoverIcon(PointerIcon.Hand)
                                .clickable(
                                    role = Role.Button,
                                    onClickLabel = "Download Resume PDF"
                                ) { onDownloadResume() }
                                .padding(horizontal = Spacing.lg, vertical = Spacing.sm)
                        ) {
                            Text(
                                text = "📄 Download PDF",
                                color = BgBase,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(Spacing.md))

                    // Education details
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(Corners.button))
                            .background(BgElevated)
                            .padding(Spacing.md)
                    ) {
                        Column {
                            Text(
                                text = "🎓 Bachelor of Engineering in Electronics and Communication Engineering",
                                color = TextPrimary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Anna University – SCAD CET (2018 – 2022) | 79.50%",
                                color = BrandSecondary,
                                fontSize = 13.sp,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(Spacing.xxl))

        // Contact Section
        Column(modifier = onContactPositioned(Modifier.fillMaxWidth())) {
            SectionHeader(
                eyebrow = "Get In Touch",
                title = "Contact & Inquiries",
                subtitle = "Open to discussing high-reliability Android architecture, real-time telemetry systems, and Android engineering roles."
            )

            Spacer(modifier = Modifier.height(Spacing.lg))

            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val columns = when {
                    maxWidth >= 960.dp -> 3
                    maxWidth >= 620.dp -> 2
                    else -> 1
                }
                val totalGap = Spacing.md * (columns - 1)
                val cardWidth = (maxWidth - totalGap) / columns
                val cardModifier = if (columns == 1) Modifier.fillMaxWidth() else Modifier.width(cardWidth)

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.md),
                    verticalArrangement = Arrangement.spacedBy(Spacing.md)
                ) {
                    ContactCard(
                        title = "Primary Email",
                        value = "pranithrajamoses@gmail.com",
                        actionLabel = "Send Email ↗",
                        onClick = { onOpenUrl("mailto:pranithrajamoses@gmail.com") },
                        modifier = cardModifier
                    )

                    ContactCard(
                        title = "GitHub Profile",
                        value = "github.com/pranithrajamoses-dev",
                        actionLabel = "View Code ↗",
                        onClick = { onOpenUrl("https://github.com/pranithrajamoses-dev") },
                        modifier = cardModifier
                    )

                    ContactCard(
                        title = "Location",
                        value = "Riyadh, Saudi Arabia",
                        actionLabel = "Available for Relocation & Remote",
                        onClick = null,
                        modifier = cardModifier
                    )
                }
            }
        }
    }
}

@Composable
private fun ContactCard(
    title: String,
    value: String,
    actionLabel: String,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier
) {
    val interactiveModifier = if (onClick != null) {
        Modifier
            .pointerHoverIcon(PointerIcon.Hand)
            .clickable(
                role = Role.Button,
                onClickLabel = "$title: $actionLabel"
            ) { onClick() }
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(Corners.card))
            .background(BgSurface)
            .border(1.dp, BorderSubtle, RoundedCornerShape(Corners.card))
            .then(interactiveModifier)
            .padding(Spacing.lg)
    ) {
        Column {
            Text(
                text = title,
                color = TextSecondary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(Spacing.xs))
            Text(
                text = value,
                color = TextPrimary,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
            Spacer(modifier = Modifier.height(Spacing.sm))
            Text(
                text = actionLabel,
                color = BrandPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
