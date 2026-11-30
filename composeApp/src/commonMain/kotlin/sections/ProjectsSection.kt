package sections

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import components.SectionHeader
import components.TechChip
import model.PortfolioData
import model.ProjectItem
import theme.BgElevated
import theme.BgSurface
import theme.BorderActive
import theme.BorderSubtle
import theme.BrandPrimary
import theme.BrandSecondary
import theme.Corners
import theme.Spacing
import theme.TextMuted
import theme.TextPrimary
import theme.TextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProjectsSection(
    modifier: Modifier = Modifier,
    isCompact: Boolean = false
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = Spacing.xxl)
    ) {
        SectionHeader(
            eyebrow = "Selected Works",
            title = "Featured Engineering Projects",
            subtitle = "Production-deployed real-time control software, hardware telemetry interfaces, and scalable mobile systems."
        )

        Spacer(modifier = Modifier.height(Spacing.xl))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {
            PortfolioData.projects.forEach { project ->
                ProjectCard(
                    project = project,
                    isCompact = isCompact
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProjectCard(
    project: ProjectItem,
    isCompact: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(Corners.card))
            .background(BgSurface)
            .border(1.dp, BorderSubtle, RoundedCornerShape(Corners.card))
            .padding(Spacing.xl)
    ) {
        Column {
            // Top Bar: Category on left, Metric tag on right
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(Corners.badge))
                        .background(BgElevated)
                        .border(1.dp, BorderSubtle, RoundedCornerShape(Corners.badge))
                        .padding(horizontal = Spacing.sm, vertical = 4.dp)
                ) {
                    Text(
                        text = project.category.uppercase(),
                        color = BrandPrimary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(Corners.badge))
                        .background(BgElevated)
                        .border(1.dp, BrandSecondary, RoundedCornerShape(Corners.badge))
                        .padding(horizontal = Spacing.sm, vertical = 4.dp)
                ) {
                    Text(
                        text = project.metric,
                        color = BrandSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(modifier = Modifier.height(Spacing.md))

            // Project Title
            Text(
                text = project.title,
                color = TextPrimary,
                fontSize = if (isCompact) 18.sp else 21.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(Spacing.xs))

            // Summary
            Text(
                text = project.summary,
                color = TextSecondary,
                fontSize = 14.sp,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(Spacing.md))

            // Highlights
            project.highlights.forEach { highlight ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                ) {
                    Text(
                        text = "•",
                        color = BrandPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.width(16.dp)
                    )
                    Text(
                        text = highlight,
                        color = TextSecondary,
                        fontSize = 13.sp,
                        lineHeight = 21.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(Spacing.md))

            // Tech Chips
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                verticalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                project.techChips.forEach { chip ->
                    TechChip(text = chip)
                }
            }
        }
    }
}
