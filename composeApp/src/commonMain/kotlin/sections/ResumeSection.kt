package sections

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import components.AppButton
import components.AppIcons
import components.ButtonVariant
import components.Eyebrow
import components.SectionContainer
import components.panel
import model.PortfolioData
import theme.AppColors
import theme.AppTheme
import theme.WindowSize

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ResumeSection(
    onDownloadResume: () -> Unit,
    onOpenResume: () -> Unit,
    modifier: Modifier = Modifier
) {
    val windowSize = AppTheme.windowSize
    SectionContainer(modifier = modifier) {
        val panelPadding = when (windowSize) {
            WindowSize.Compact -> 24.dp
            WindowSize.Medium -> 36.dp
            WindowSize.Expanded -> 48.dp
        }
        val panelModifier = Modifier.fillMaxWidth().panel().padding(panelPadding)
        val buttons = @Composable {
            AppButton(
                text = "Download resume",
                onClick = onDownloadResume,
                leadingIcon = AppIcons.Download,
                onClickLabel = "Download resume (PDF)"
            )
            AppButton(
                text = "Open in new tab",
                onClick = onOpenResume,
                variant = ButtonVariant.Secondary,
                trailingIcon = AppIcons.ExternalLink,
                onClickLabel = "Open resume PDF in a new tab"
            )
        }
        if (windowSize == WindowSize.Expanded) {
            Row(panelModifier, verticalAlignment = Alignment.CenterVertically) {
                ResumeText(Modifier.weight(1f))
                Spacer(Modifier.width(40.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) { buttons() }
            }
        } else {
            Column(panelModifier) {
                ResumeText(Modifier.fillMaxWidth())
                Spacer(Modifier.height(28.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) { buttons() }
            }
        }
    }
}

@Composable
private fun ResumeText(modifier: Modifier = Modifier) {
    val type = AppTheme.type
    Column(modifier = modifier) {
        Eyebrow("Resume")
        Spacer(Modifier.height(12.dp))
        Text(
            text = "Download my resume",
            style = type.h2Small,
            color = AppColors.TextPrimary,
            modifier = Modifier.semantics { heading() }
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = "A PDF summary of my experience, projects, skills and education.",
            style = type.bodyLarge,
            color = AppColors.TextSecondary
        )
        Spacer(Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(AppIcons.File, contentDescription = null, tint = AppColors.TextMuted, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(8.dp))
            Text(PortfolioData.resume.description, style = type.small, color = AppColors.TextMuted)
        }
    }
}
