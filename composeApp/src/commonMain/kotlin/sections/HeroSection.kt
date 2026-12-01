package sections

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import components.MetricBadge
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HeroSection(
    onNavigateToSection: (String) -> Unit,
    onDownloadResume: () -> Unit,
    modifier: Modifier = Modifier,
    isCompact: Boolean = false
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = if (isCompact) Spacing.xl else Spacing.xxl)
    ) {
        // Location & Availability Pill
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clip(RoundedCornerShape(Corners.badge))
                .background(BgSurface)
                .border(1.dp, BorderSubtle, RoundedCornerShape(Corners.badge))
                .padding(horizontal = Spacing.sm, vertical = Spacing.xxs)
        ) {
            Text(
                text = "📍 Riyadh, Saudi Arabia • Available for Systems & Android Roles",
                color = BrandPrimary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = FontFamily.Monospace
            )
        }

        Spacer(modifier = Modifier.height(Spacing.lg))

        // Name
        Text(
            text = "Pranith Raja Moses",
            color = TextPrimary,
            fontSize = if (isCompact) 32.sp else 44.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = if (isCompact) 38.sp else 50.sp,
            modifier = Modifier.semantics { heading() }
        )

        Spacer(modifier = Modifier.height(Spacing.xs))

        // Professional Title
        Text(
            text = "Android Software Engineer | Kotlin & Java | Real-Time Systems",
            color = BrandPrimary,
            fontSize = if (isCompact) 18.sp else 22.sp,
            fontWeight = FontWeight.SemiBold,
            lineHeight = 28.sp
        )

        Spacer(modifier = Modifier.height(Spacing.md))

        // Narrative Pitch
        Text(
            text = "Engineering high-reliability native Android applications, sub-100ms UDP socket telemetry, and mission-critical hardware interfaces for defense flight line operations at AVC Defense. Specializing in modern Jetpack Compose UI, modular Clean Architecture, Coroutines/StateFlow state management, and robust low-latency systems.",
            color = TextSecondary,
            fontSize = 16.sp,
            lineHeight = 26.sp,
            modifier = Modifier.fillMaxWidth(if (isCompact) 1f else 0.85f)
        )

        Spacer(modifier = Modifier.height(Spacing.xl))

        // CTA Buttons (>= 48dp touch height)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            // View Projects
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .clip(RoundedCornerShape(Corners.button))
                    .background(BrandPrimary)
                    .pointerHoverIcon(PointerIcon.Hand)
                    .clickable(
                        role = Role.Button,
                        onClickLabel = "Scroll to Featured Projects"
                    ) { onNavigateToSection("projects") }
                    .padding(horizontal = Spacing.lg, vertical = Spacing.sm)
            ) {
                Text(
                    text = "View Featured Projects",
                    color = BgBase,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Download Resume
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .clip(RoundedCornerShape(Corners.button))
                    .background(BgSurface)
                    .border(1.dp, BorderActive, RoundedCornerShape(Corners.button))
                    .pointerHoverIcon(PointerIcon.Hand)
                    .clickable(
                        role = Role.Button,
                        onClickLabel = "Download Resume PDF"
                    ) { onDownloadResume() }
                    .padding(horizontal = Spacing.lg, vertical = Spacing.sm)
            ) {
                Text(
                    text = "📄 Download Resume (PDF)",
                    color = TextPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            // Contact Me
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .clip(RoundedCornerShape(Corners.button))
                    .background(BgSurface)
                    .border(1.dp, BorderSubtle, RoundedCornerShape(Corners.button))
                    .pointerHoverIcon(PointerIcon.Hand)
                    .clickable(
                        role = Role.Button,
                        onClickLabel = "Scroll to Contact section"
                    ) { onNavigateToSection("contact") }
                    .padding(horizontal = Spacing.lg, vertical = Spacing.sm)
            ) {
                Text(
                    text = "Contact Me",
                    color = TextSecondary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(Spacing.xxl))

        // Verified Metrics Grid
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            PortfolioData.metrics.forEach { metric ->
                MetricBadge(data = metric)
            }
        }
    }
}
