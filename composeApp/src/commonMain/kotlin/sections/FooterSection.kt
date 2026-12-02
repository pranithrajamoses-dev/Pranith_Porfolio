package sections

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import components.ContentColumn
import components.appClickable
import components.focusRing
import components.hairlines
import components.rememberFocusRingVisible
import model.PortfolioData
import theme.AppColors
import theme.AppTheme
import theme.Radii
import theme.WindowSize
import util.currentYear

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FooterSection(
    onOpenUrl: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val type = AppTheme.type
    val compact = AppTheme.windowSize == WindowSize.Compact
    val year = remember { currentYear() }
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(AppColors.Background)
            .hairlines(top = true)
            .padding(top = 40.dp, bottom = 32.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        ContentColumn {
            val identity = @Composable {
                Column {
                    Text(PortfolioData.name, style = type.strong, color = AppColors.TextPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Android Software Engineer · ${PortfolioData.location}",
                        style = type.small,
                        color = AppColors.TextSecondary
                    )
                }
            }
            val links = @Composable {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    FooterLink(PortfolioData.email) { onOpenUrl("mailto:${PortfolioData.email}") }
                    FooterLink("GitHub") { onOpenUrl(PortfolioData.githubUrl) }
                    PortfolioData.linkedInUrl?.let { url -> FooterLink("LinkedIn") { onOpenUrl(url) } }
                }
            }
            if (compact) {
                identity()
                Spacer(Modifier.height(16.dp))
                links()
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    identity()
                    links()
                }
            }
            Spacer(Modifier.height(24.dp))
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .hairlines(top = true, color = AppColors.TagFill)
                    .padding(top = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val small = type.label.copy(fontWeight = type.small.fontWeight)
                Text("© $year ${PortfolioData.name}", style = small, color = AppColors.TextMuted)
                Text("Built with Kotlin and Compose Multiplatform", style = small, color = AppColors.TextMuted)
            }
        }
    }
}

@Composable
private fun FooterLink(text: String, onClick: () -> Unit) {
    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()
    val showFocusRing = rememberFocusRingVisible(interactionSource)
    val color by animateColorAsState(
        targetValue = if (hovered) AppColors.Accent else AppColors.TextSecondary,
        animationSpec = tween(150),
        label = "footerLink"
    )
    Box(
        modifier = Modifier
            .focusRing(showFocusRing, Radii.tag)
            .heightIn(min = 32.dp)
            .clip(RoundedCornerShape(Radii.tag))
            .appClickable(interactionSource, role = androidx.compose.ui.semantics.Role.Button, onClick = onClick),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(text, style = AppTheme.type.small, color = color)
    }
}
