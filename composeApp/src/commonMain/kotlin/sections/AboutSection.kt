package sections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import components.Eyebrow
import components.SectionContainer
import components.SectionHeader
import model.PortfolioData
import theme.AppColors
import theme.AppTheme
import theme.WindowSize

@Composable
fun AboutSection(modifier: Modifier = Modifier) {
    val windowSize = AppTheme.windowSize
    SectionContainer(
        modifier = modifier,
        background = AppColors.BackgroundBand,
        topBorder = true,
        bottomBorder = true
    ) {
        SectionHeader(eyebrow = "About", title = PortfolioData.aboutTitle)
        Spacer(Modifier.height(40.dp))
        if (windowSize == WindowSize.Expanded) {
            Row(horizontalArrangement = Arrangement.spacedBy(48.dp)) {
                AboutParagraphs(Modifier.weight(1.7f))
                FocusAreas(Modifier.weight(1f))
            }
        } else {
            AboutParagraphs(Modifier.fillMaxWidth())
            Spacer(Modifier.height(40.dp))
            FocusAreas(Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun AboutParagraphs(modifier: Modifier = Modifier) {
    val style = AppTheme.type.bodyLarge.copy(lineHeight = AppTheme.type.lead.lineHeight)
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(18.dp)) {
        PortfolioData.aboutParagraphs.forEach { paragraph ->
            Text(paragraph, style = style, color = AppColors.TextSecondary)
        }
    }
}

@Composable
private fun FocusAreas(modifier: Modifier = Modifier) {
    val type = AppTheme.type
    Column(modifier = modifier) {
        Eyebrow("Focus areas", color = AppColors.TextMuted)
        Spacer(Modifier.height(16.dp))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            PortfolioData.focusAreas.forEach { area ->
                Row {
                    Box(
                        Modifier
                            .padding(top = 9.dp, end = 12.dp)
                            .size(6.dp)
                            .clip(RoundedCornerShape(1.dp))
                            .background(AppColors.Accent)
                    )
                    Text(area, style = type.body.copy(lineHeight = type.small.lineHeight), color = AppColors.TextPrimary)
                }
            }
        }
    }
}
