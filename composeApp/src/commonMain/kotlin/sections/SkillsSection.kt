package sections

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import components.SectionHeader
import components.TechChip
import model.PortfolioData
import model.SkillCategory
import theme.BgSurface
import theme.BorderSubtle
import theme.Corners
import theme.Spacing
import theme.TextPrimary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SkillsSection(
    modifier: Modifier = Modifier,
    isCompact: Boolean = false
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = if (isCompact) Spacing.xl else Spacing.xxl)
    ) {
        SectionHeader(
            eyebrow = "Technical Competencies",
            title = "Skills & Domain Expertise",
            subtitle = "Rigorous systems engineering foundation backed by modern native Android, asynchronous concurrency, and hardware protocol integration."
        )

        Spacer(modifier = Modifier.height(Spacing.xl))

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val columns = when {
                maxWidth >= 960.dp -> 3
                maxWidth >= 620.dp -> 2
                else -> 1
            }
            val totalGap = Spacing.md * (columns - 1)
            val cardWidth = (maxWidth - totalGap) / columns

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.md),
                verticalArrangement = Arrangement.spacedBy(Spacing.md)
            ) {
                PortfolioData.skillCategories.forEach { category ->
                    SkillCard(
                        category = category,
                        modifier = if (columns == 1) {
                            Modifier.fillMaxWidth()
                        } else {
                            Modifier.width(cardWidth)
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SkillCard(
    category: SkillCategory,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(Corners.card))
            .background(BgSurface)
            .border(1.dp, BorderSubtle, RoundedCornerShape(Corners.card))
            .padding(Spacing.lg)
    ) {
        Column {
            Text(
                text = category.categoryName,
                color = TextPrimary,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(Spacing.sm))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                verticalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                category.skills.forEach { skill ->
                    TechChip(text = skill)
                }
            }
        }
    }
}
