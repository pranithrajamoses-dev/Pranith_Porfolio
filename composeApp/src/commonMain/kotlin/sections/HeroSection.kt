package sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import components.AppButton
import components.AppIcons
import components.ButtonVariant
import components.DividedFlowRow
import components.Eyebrow
import components.SectionContainer
import components.hairlines
import components.panel
import model.PortfolioData
import theme.AppColors
import theme.AppTheme
import theme.WindowSize

private const val NAME_WIDTH_EM = 9.1f

@Composable
fun HeroSection(
    onViewProjects: () -> Unit,
    onDownloadResume: () -> Unit,
    onContact: () -> Unit,
    modifier: Modifier = Modifier
) {
    val windowSize = AppTheme.windowSize
    val (top, bottom) = when (windowSize) {
        WindowSize.Expanded -> 104.dp to 96.dp
        WindowSize.Medium -> 80.dp to 72.dp
        WindowSize.Compact -> 56.dp to 56.dp
    }
    SectionContainer(modifier = modifier, topPadding = top, bottomPadding = bottom) {
        if (windowSize == WindowSize.Expanded) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(56.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                HeroIntro(onViewProjects, onDownloadResume, onContact, Modifier.weight(1f))
                AtAGlancePanel(Modifier.width(400.dp))
            }
        } else {
            HeroIntro(onViewProjects, onDownloadResume, onContact, Modifier.fillMaxWidth())
            Spacer(Modifier.height(if (windowSize == WindowSize.Compact) 40.dp else 48.dp))
            AtAGlancePanel(Modifier.fillMaxWidth().widthIn(max = 560.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HeroIntro(
    onViewProjects: () -> Unit,
    onDownloadResume: () -> Unit,
    onContact: () -> Unit,
    modifier: Modifier = Modifier
) {
    val type = AppTheme.type
    Column(modifier = modifier) {
        BoxWithConstraints(Modifier.fillMaxWidth()) {
            // Keep the name on one line: Inter Bold at -3% tracking is about 8.8 em wide.
            val fittedSize = minOf(type.display.fontSize.value, maxWidth.value / NAME_WIDTH_EM)
            Text(
                text = PortfolioData.name,
                style = type.display.copy(fontSize = fittedSize.sp),
                color = AppColors.TextPrimary,
                modifier = Modifier.semantics { heading() }
            )
        }
        Spacer(Modifier.height(20.dp))
        DividedFlowRow(
            items = PortfolioData.titleParts,
            style = type.heroTitle,
            color = AppColors.TextPrimary
        )
        Spacer(Modifier.height(24.dp))
        Text(
            text = PortfolioData.intro,
            style = type.lead,
            color = AppColors.TextSecondary,
            modifier = Modifier.widthIn(max = 620.dp)
        )
        Spacer(Modifier.height(20.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(AppIcons.Pin, contentDescription = null, tint = AppColors.TextMuted, modifier = Modifier.size(18.dp))
            Text(PortfolioData.location, style = type.bodySmall, color = AppColors.TextSecondary)
        }
        Spacer(Modifier.height(36.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AppButton(text = "View my projects", onClick = onViewProjects)
            AppButton(
                text = "Download resume",
                onClick = onDownloadResume,
                variant = ButtonVariant.Secondary,
                leadingIcon = AppIcons.Download,
                onClickLabel = "Download resume (PDF)"
            )
            AppButton(
                text = "Get in touch",
                onClick = onContact,
                variant = ButtonVariant.Text,
                trailingIcon = AppIcons.ArrowRight,
                onClickLabel = "Go to the contact section"
            )
        }
    }
}

@Composable
private fun AtAGlancePanel(modifier: Modifier = Modifier) {
    val type = AppTheme.type
    val items = PortfolioData.glance
    Column(modifier = modifier.panel(AppColors.BackgroundBand).padding(28.dp)) {
        Eyebrow("At a glance", color = AppColors.TextMuted, style = type.overline)
        Spacer(Modifier.height(8.dp))
        items.forEachIndexed { index, item ->
            val isLast = index == items.lastIndex
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .hairlines(bottom = !isLast)
                    .padding(top = 16.dp, bottom = if (isLast) 0.dp else 16.dp)
            ) {
                Text(item.label, style = type.label, color = AppColors.TextMuted)
                Spacer(Modifier.height(4.dp))
                Text(item.value, style = type.strong, color = AppColors.TextPrimary)
                if (item.detail != null) {
                    Spacer(Modifier.height(2.dp))
                    Text(item.detail, style = type.small, color = AppColors.TextSecondary)
                }
            }
        }
    }
}
