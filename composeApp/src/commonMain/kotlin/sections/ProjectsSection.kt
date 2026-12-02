package sections

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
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
import components.BulletList
import components.Eyebrow
import components.SectionContainer
import components.SectionHeader
import components.TagList
import components.hairlines
import model.PortfolioData
import model.ProjectItem
import theme.AppColors
import theme.AppTheme
import theme.WindowSize

@Composable
fun ProjectsSection(modifier: Modifier = Modifier) {
    SectionContainer(modifier = modifier) {
        SectionHeader(
            eyebrow = "Projects",
            title = "Selected projects",
            subtitle = PortfolioData.projectsIntro
        )
        Spacer(Modifier.height(40.dp))
        PortfolioData.projects.forEach { ProjectRow(it) }
    }
}

@Composable
private fun ProjectRow(project: ProjectItem) {
    val windowSize = AppTheme.windowSize
    val rowModifier = Modifier
        .fillMaxWidth()
        .hairlines(top = true)
        .padding(vertical = if (windowSize == WindowSize.Compact) 32.dp else 40.dp)
    if (windowSize == WindowSize.Expanded) {
        Row(rowModifier, horizontalArrangement = Arrangement.spacedBy(40.dp)) {
            ProjectMetaColumn(project, Modifier.width(240.dp))
            ProjectBody(project, Modifier.weight(1f))
        }
    } else {
        Column(rowModifier) {
            ProjectMetaInline(project)
            Spacer(Modifier.height(16.dp))
            ProjectBody(project, Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun ProjectMetaColumn(project: ProjectItem, modifier: Modifier) {
    val type = AppTheme.type
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(project.number, style = type.small.copy(fontWeight = type.strong.fontWeight), color = AppColors.Accent)
        Spacer(Modifier.height(0.dp))
        Text(project.category, style = type.strongSmall, color = AppColors.TextPrimary)
        project.organization?.let { Text(it, style = type.small, color = AppColors.TextSecondary) }
        project.period?.let { Text(it, style = type.small, color = AppColors.TextMuted) }
        Text(project.platform, style = type.small, color = AppColors.TextMuted)
    }
}

@Composable
private fun ProjectMetaInline(project: ProjectItem) {
    val type = AppTheme.type
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(project.number, style = type.small.copy(fontWeight = type.strong.fontWeight), color = AppColors.Accent)
            Text(project.category, style = type.strongSmall, color = AppColors.TextPrimary)
        }
        Text(
            text = listOfNotNull(project.organization, project.period, project.platform).joinToString(" · "),
            style = type.small,
            color = AppColors.TextMuted
        )
    }
}

@Composable
private fun ProjectBody(project: ProjectItem, modifier: Modifier) {
    val type = AppTheme.type
    Column(modifier = modifier) {
        Text(
            text = project.title,
            style = type.projectTitle,
            color = AppColors.TextPrimary,
            modifier = Modifier.semantics { heading() }
        )
        Spacer(Modifier.height(10.dp))
        Text(project.summary, style = type.bodyLarge, color = AppColors.TextSecondary)
        Spacer(Modifier.height(24.dp))
        BoxWithConstraints(Modifier.fillMaxWidth()) {
            val sideBySide = maxWidth >= 600.dp && project.highlights.isNotEmpty()
            if (sideBySide) {
                Row(horizontalArrangement = Arrangement.spacedBy(40.dp)) {
                    LabelledList("My role", project.responsibilities, Modifier.weight(1.15f))
                    LabelledList("Highlights", project.highlights, Modifier.weight(1f))
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
                    LabelledList("My role", project.responsibilities, Modifier.fillMaxWidth())
                    if (project.highlights.isNotEmpty()) {
                        LabelledList("Highlights", project.highlights, Modifier.fillMaxWidth())
                    }
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        TagList(project.techChips, small = true)
    }
}

@Composable
private fun LabelledList(label: String, items: List<String>, modifier: Modifier) {
    Column(modifier = modifier) {
        Eyebrow(label, color = AppColors.TextMuted, style = AppTheme.type.overline)
        Spacer(Modifier.height(10.dp))
        BulletList(
            items = items,
            style = AppTheme.type.bodySmall,
            color = AppColors.TagText,
            itemSpacing = 8.dp
        )
    }
}
