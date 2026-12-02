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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import components.AppIcons
import components.Eyebrow
import components.IconTile
import components.SectionContainer
import components.panel
import model.PortfolioData
import theme.AppColors
import theme.AppTheme
import theme.WindowSize

@Composable
fun EducationSection(modifier: Modifier = Modifier) {
    val windowSize = AppTheme.windowSize
    val education = PortfolioData.education
    val verticalPadding = if (windowSize == WindowSize.Compact) 56.dp else 72.dp
    SectionContainer(
        modifier = modifier,
        background = AppColors.BackgroundBand,
        topBorder = true,
        bottomBorder = true,
        topPadding = verticalPadding,
        bottomPadding = verticalPadding
    ) {
        Eyebrow("Education", modifier = Modifier.semantics { heading() })
        Spacer(Modifier.height(20.dp))
        val panelModifier = Modifier
            .fillMaxWidth()
            .panel()
            .padding(
                horizontal = if (windowSize == WindowSize.Compact) 20.dp else 32.dp,
                vertical = 28.dp
            )
        if (windowSize == WindowSize.Compact) {
            Column(panelModifier, verticalArrangement = Arrangement.spacedBy(20.dp)) {
                Degree(Modifier.fillMaxWidth())
                Stats(Modifier.padding(start = 60.dp))
            }
        } else {
            Row(panelModifier, verticalAlignment = Alignment.CenterVertically) {
                Degree(Modifier.weight(1f))
                Spacer(Modifier.width(40.dp))
                Stats()
            }
        }
    }
}

@Composable
private fun Degree(modifier: Modifier = Modifier) {
    val education = PortfolioData.education
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        IconTile(AppIcons.GraduationCap, tileSize = 44.dp, iconSize = 22.dp)
        Column {
            Text(education.degree, style = AppTheme.type.panelTitle, color = AppColors.TextPrimary)
            Spacer(Modifier.height(4.dp))
            Text(education.institution, style = AppTheme.type.body.copy(lineHeight = AppTheme.type.small.lineHeight), color = AppColors.TextSecondary)
        }
    }
}

@Composable
private fun Stats(modifier: Modifier = Modifier) {
    val education = PortfolioData.education
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(40.dp)) {
        Stat("Years", education.years)
        Stat("Score", education.score)
    }
}

@Composable
private fun Stat(label: String, value: String) {
    Column {
        Text(label, style = AppTheme.type.label, color = AppColors.TextMuted)
        Spacer(Modifier.height(4.dp))
        Text(value, style = AppTheme.type.strong, color = AppColors.TextPrimary)
    }
}
