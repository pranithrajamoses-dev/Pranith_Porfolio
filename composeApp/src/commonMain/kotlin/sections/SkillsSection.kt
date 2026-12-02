package sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.SectionContainer
import components.SectionHeader
import components.TagList
import components.hairlines
import model.PortfolioData
import model.SkillCategory
import theme.AppColors
import theme.AppTheme
import theme.WindowSize

/** Skills grouped by category as plain tags; no ratings, bars or percentages. */
@Composable
fun SkillsSection(modifier: Modifier = Modifier) {
    SectionContainer(modifier = modifier) {
        SectionHeader(
            eyebrow = "Skills",
            title = "Technical skills",
            subtitle = PortfolioData.skillsIntro
        )
        Spacer(Modifier.height(40.dp))
        Column(Modifier.fillMaxWidth().hairlines(top = true)) {
            PortfolioData.skillCategories.forEach { SkillRow(it) }
        }
    }
}

@Composable
private fun SkillRow(category: SkillCategory) {
    val windowSize = AppTheme.windowSize
    val rowModifier = Modifier
        .fillMaxWidth()
        .hairlines(bottom = true)
        .padding(vertical = 22.dp)
    val title = @Composable { mod: Modifier ->
        Text(category.categoryName, style = AppTheme.type.strong, color = AppColors.TextPrimary, modifier = mod)
    }
    if (windowSize == WindowSize.Compact) {
        Column(rowModifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            title(Modifier)
            TagList(category.skills)
        }
    } else {
        Row(rowModifier, horizontalArrangement = Arrangement.spacedBy(32.dp)) {
            title(
                Modifier
                    .width(if (windowSize == WindowSize.Expanded) 240.dp else 190.dp)
                    .padding(top = 6.dp)
            )
            TagList(category.skills, modifier = Modifier.weight(1f))
        }
    }
}
