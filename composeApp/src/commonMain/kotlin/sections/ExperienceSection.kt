package sections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import components.BulletList
import components.SectionContainer
import components.SectionHeader
import components.TagList
import model.ExperienceItem
import model.PortfolioData
import theme.AppColors
import theme.AppTheme
import theme.WindowSize

@Composable
fun ExperienceSection(modifier: Modifier = Modifier) {
    SectionContainer(
        modifier = modifier,
        background = AppColors.BackgroundBand,
        topBorder = true,
        bottomBorder = true
    ) {
        SectionHeader(eyebrow = "Experience", title = "Professional experience")
        Spacer(Modifier.height(48.dp))
        val items = PortfolioData.experiences
        items.forEachIndexed { index, item ->
            ExperienceEntry(item, isLast = index == items.lastIndex)
        }
    }
}

@Composable
private fun ExperienceEntry(item: ExperienceItem, isLast: Boolean) {
    val windowSize = AppTheme.windowSize
    val bottomSpacing = if (isLast) 8.dp else 48.dp
    if (windowSize == WindowSize.Compact) {
        Column(Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(item.period, style = AppTheme.type.strongSmall, color = AppColors.TextPrimary)
                if (item.isCurrent) CurrentPill()
            }
            Spacer(Modifier.height(16.dp))
            TimelineBody(item, bottomSpacing, Modifier.fillMaxWidth())
        }
    } else {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(40.dp)) {
            Column(
                modifier = Modifier
                    .width(if (windowSize == WindowSize.Expanded) 220.dp else 170.dp)
                    .padding(top = 2.dp)
            ) {
                Text(item.period, style = AppTheme.type.strongSmall, color = AppColors.TextPrimary)
                if (item.isCurrent) {
                    Spacer(Modifier.height(8.dp))
                    CurrentPill()
                }
            }
            TimelineBody(item, bottomSpacing, Modifier.weight(1f))
        }
    }
}

@Composable
private fun TimelineBody(item: ExperienceItem, bottomSpacing: androidx.compose.ui.unit.Dp, modifier: Modifier) {
    val type = AppTheme.type
    Column(
        modifier = modifier
            .drawBehind {
                val railX = 1.dp.toPx()
                drawLine(
                    color = AppColors.Border,
                    start = Offset(railX, 0f),
                    end = Offset(railX, size.height),
                    strokeWidth = 2.dp.toPx()
                )
                val center = Offset(railX, 14.dp.toPx())
                drawCircle(AppColors.BackgroundBand, radius = 6.dp.toPx(), center = center)
                drawCircle(AppColors.Accent, radius = 5.dp.toPx(), center = center, style = Stroke(2.dp.toPx()))
            }
            .padding(start = 32.dp, bottom = bottomSpacing)
    ) {
        Text(
            text = item.role,
            style = type.h3,
            color = AppColors.TextPrimary,
            modifier = Modifier.semantics { heading() }
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = FontWeight.SemiBold)) { append(item.company) }
                withStyle(SpanStyle(color = AppColors.TextMuted)) { append(" · ${item.location}") }
            },
            style = type.body.copy(lineHeight = type.small.lineHeight),
            color = AppColors.TextPrimary
        )
        Spacer(Modifier.height(4.dp))
        Text(item.domain, style = type.small, color = AppColors.TextMuted)
        Spacer(Modifier.height(18.dp))
        BulletList(
            items = item.bulletPoints,
            style = type.body,
            color = AppColors.TextSecondary,
            itemSpacing = 10.dp
        )
        Spacer(Modifier.height(18.dp))
        TagList(item.technologies, outlined = true, small = true)
    }
}

@Composable
private fun CurrentPill() {
    Text(
        text = "Current",
        style = AppTheme.type.pill,
        color = AppColors.AccentHover,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(AppColors.AccentTint)
            .padding(horizontal = 10.dp, vertical = 3.dp)
    )
}
