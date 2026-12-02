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
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import components.AppButton
import components.AppIcons
import components.ButtonSize
import components.ButtonVariant
import components.Eyebrow
import components.IconTile
import components.SectionContainer
import components.hairlines
import components.panel
import components.softShadow
import kotlinx.coroutines.delay
import model.ContactChannel
import model.ContactKind
import model.PortfolioData
import theme.AppColors
import theme.AppTheme
import theme.Radii
import theme.WindowSize

private const val COPIED_FEEDBACK_MS = 2_000L

@Composable
fun ContactSection(
    onOpenUrl: (String) -> Unit,
    onCopy: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val windowSize = AppTheme.windowSize
    val (top, bottom) = when (windowSize) {
        WindowSize.Expanded -> 104.dp to 104.dp
        WindowSize.Medium -> 80.dp to 80.dp
        WindowSize.Compact -> 64.dp to 64.dp
    }
    SectionContainer(
        modifier = modifier,
        background = AppColors.BackgroundBand,
        topBorder = true,
        topPadding = top,
        bottomPadding = bottom
    ) {
        if (windowSize == WindowSize.Expanded) {
            Row(horizontalArrangement = Arrangement.spacedBy(64.dp)) {
                ContactIntro(Modifier.weight(1f))
                ContactPanel(onOpenUrl, onCopy, Modifier.weight(1.75f))
            }
        } else {
            ContactIntro(Modifier.fillMaxWidth())
            Spacer(Modifier.height(40.dp))
            ContactPanel(onOpenUrl, onCopy, Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun ContactIntro(modifier: Modifier = Modifier) {
    val type = AppTheme.type
    Column(modifier = modifier) {
        Eyebrow("Contact")
        Spacer(Modifier.height(12.dp))
        Text(
            text = "Get in touch",
            style = type.h2,
            color = AppColors.TextPrimary,
            modifier = Modifier.semantics { heading() }
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = PortfolioData.contactIntro,
            style = type.bodyLarge.copy(lineHeight = type.lead.lineHeight),
            color = AppColors.TextSecondary
        )
        Spacer(Modifier.height(12.dp))
        Text(PortfolioData.contactLocation, style = type.bodySmall, color = AppColors.TextMuted)
    }
}

@Composable
private fun ContactPanel(
    onOpenUrl: (String) -> Unit,
    onCopy: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.softShadow(Radii.panel).panel()) {
        val stacked = maxWidth < 560.dp
        val channels = PortfolioData.contactChannels
        Column(Modifier.fillMaxWidth()) {
            channels.forEachIndexed { index, channel ->
                ContactRow(
                    channel = channel,
                    stacked = stacked,
                    showDivider = index != channels.lastIndex,
                    onOpenUrl = onOpenUrl,
                    onCopy = onCopy
                )
            }
        }
    }
}

@Composable
private fun ContactRow(
    channel: ContactChannel,
    stacked: Boolean,
    showDivider: Boolean,
    onOpenUrl: (String) -> Unit,
    onCopy: (String) -> Unit
) {
    val icon = when (channel.kind) {
        ContactKind.Email -> AppIcons.Mail
        ContactKind.Phone -> AppIcons.Phone
        ContactKind.GitHub -> AppIcons.Code
        ContactKind.LinkedIn -> AppIcons.Profile
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .hairlines(bottom = showDivider)
            .padding(horizontal = if (stacked) 18.dp else 28.dp, vertical = 22.dp)
    ) {
        if (stacked) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconTile(icon)
                Spacer(Modifier.width(16.dp))
                ContactValue(channel, Modifier.weight(1f))
            }
            Spacer(Modifier.height(12.dp))
            ContactActions(channel, onOpenUrl, onCopy, Modifier.padding(start = 56.dp))
        } else {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconTile(icon)
                Spacer(Modifier.width(16.dp))
                ContactValue(channel, Modifier.weight(1f))
                Spacer(Modifier.width(16.dp))
                ContactActions(channel, onOpenUrl, onCopy)
            }
        }
    }
}

@Composable
private fun ContactValue(channel: ContactChannel, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(channel.label, style = AppTheme.type.label, color = AppColors.TextMuted)
        Spacer(Modifier.height(2.dp))
        SelectionContainer {
            Text(channel.displayValue, style = AppTheme.type.value, color = AppColors.TextPrimary)
        }
    }
}

@Composable
private fun ContactActions(
    channel: ContactChannel,
    onOpenUrl: (String) -> Unit,
    onCopy: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        when (channel.kind) {
            ContactKind.Email -> {
                AppButton(
                    text = "Send email",
                    onClick = { onOpenUrl(channel.url) },
                    size = ButtonSize.Medium,
                    onClickLabel = "Send an email to ${channel.displayValue}"
                )
                CopyButton(onCopy = { onCopy(channel.displayValue) })
            }
            ContactKind.Phone -> {
                AppButton(
                    text = "Call",
                    onClick = { onOpenUrl(channel.url) },
                    variant = ButtonVariant.Secondary,
                    size = ButtonSize.Medium,
                    onClickLabel = "Call ${channel.displayValue}"
                )
                channel.whatsAppUrl?.let { whatsApp ->
                    AppButton(
                        text = "WhatsApp",
                        onClick = { onOpenUrl(whatsApp) },
                        variant = ButtonVariant.Secondary,
                        size = ButtonSize.Medium,
                        leadingIcon = AppIcons.Chat,
                        onClickLabel = "Message ${channel.displayValue} on WhatsApp"
                    )
                }
            }
            ContactKind.GitHub, ContactKind.LinkedIn -> {
                AppButton(
                    text = "View profile",
                    onClick = { onOpenUrl(channel.url) },
                    variant = ButtonVariant.Secondary,
                    size = ButtonSize.Medium,
                    trailingIcon = AppIcons.ExternalLink,
                    onClickLabel = "Open ${channel.label} profile in a new tab"
                )
            }
        }
    }
}

@Composable
private fun CopyButton(onCopy: () -> Unit) {
    var copied by remember { mutableStateOf(false) }
    LaunchedEffect(copied) {
        if (copied) {
            delay(COPIED_FEEDBACK_MS)
            copied = false
        }
    }
    AppButton(
        text = if (copied) "Copied" else "Copy",
        onClick = {
            onCopy()
            copied = true
        },
        variant = ButtonVariant.Secondary,
        size = ButtonSize.Medium,
        leadingIcon = if (copied) AppIcons.Check else AppIcons.Copy,
        onClickLabel = "Copy email address",
        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
    )
}
