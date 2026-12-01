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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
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
import model.ExperienceItem
import model.PortfolioData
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

@Composable
fun ExperienceSection(
    modifier: Modifier = Modifier,
    isCompact: Boolean = false
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = if (isCompact) Spacing.xl else Spacing.xxl)
    ) {
        SectionHeader(
            eyebrow = "Career Trajectory",
            title = "Professional Experience",
            subtitle = "Track record in architecting high-stakes defense flight-line telemetry and scalable enterprise mobile applications."
        )

        Spacer(modifier = Modifier.height(Spacing.xl))

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(Spacing.lg)
        ) {
            PortfolioData.experiences.forEachIndexed { index, exp ->
                ExperienceCard(
                    experience = exp,
                    isLatest = index == 0,
                    isCompact = isCompact
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ExperienceCard(
    experience: ExperienceItem,
    isLatest: Boolean,
    isCompact: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(Corners.card))
            .background(BgSurface)
            .border(
                1.dp,
                if (isLatest) BorderActive else BorderSubtle,
                RoundedCornerShape(Corners.card)
            )
            .padding(if (isCompact) Spacing.md else Spacing.xl)
    ) {
        Column {
            // Header: Company & Tenure (wraps cleanly on compact mobile)
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(if (isLatest) BrandSecondary else BrandPrimary)
                    )
                    Spacer(modifier = Modifier.width(Spacing.sm))
                    Text(
                        text = experience.company,
                        color = TextPrimary,
                        fontSize = if (isCompact) 18.sp else 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = experience.period,
                    color = if (isLatest) BrandPrimary else TextMuted,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Monospace
                )
            }

            Spacer(modifier = Modifier.height(Spacing.xs))

            // Role & Location
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
                verticalArrangement = Arrangement.spacedBy(Spacing.xxs)
            ) {
                Text(
                    text = experience.role,
                    color = BrandPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "•",
                    color = TextMuted,
                    fontSize = 14.sp
                )
                Text(
                    text = experience.location,
                    color = TextSecondary,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(Spacing.md))

            // Bullet points
            experience.bulletPoints.forEach { point ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                ) {
                    Text(
                        text = "—",
                        color = BrandPrimary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.width(18.dp)
                    )
                    Text(
                        text = point,
                        color = TextSecondary,
                        fontSize = 14.sp,
                        lineHeight = 22.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(Spacing.md))

            // Technologies
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                verticalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                experience.technologies.forEach { tech ->
                    TechChip(text = tech)
                }
            }
        }
    }
}
