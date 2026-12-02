package components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.constrainHeight
import androidx.compose.ui.unit.constrainWidth
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import theme.AppColors
import theme.AppTheme
import theme.Dimensions
import theme.Radii

/** Full-width band with the content centred in the 1120 dp container. */
@Composable
fun SectionContainer(
    modifier: Modifier = Modifier,
    background: Color = AppColors.Background,
    topBorder: Boolean = false,
    bottomBorder: Boolean = false,
    topPadding: Dp = AppTheme.windowSize.sectionPadding,
    bottomPadding: Dp = AppTheme.windowSize.sectionPadding,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(background)
            .hairlines(top = topBorder, bottom = bottomBorder)
            .padding(top = topPadding, bottom = bottomPadding),
        contentAlignment = Alignment.TopCenter
    ) {
        ContentColumn(content = content)
    }
}

/** Centres content at the container width with the window-size gutter. */
@Composable
fun ContentColumn(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    val gutter = AppTheme.windowSize.gutter
    Column(
        modifier = modifier
            .widthIn(max = Dimensions.containerMaxWidth + gutter * 2)
            .fillMaxWidth()
            .padding(horizontal = gutter),
        content = content
    )
}

/** 1 dp dividers along the top and/or bottom edge. */
fun Modifier.hairlines(
    top: Boolean = false,
    bottom: Boolean = false,
    color: Color = AppColors.Border
): Modifier = if (!top && !bottom) this else drawBehind {
    val stroke = 1.dp.toPx()
    if (top) drawRect(color, topLeft = Offset.Zero, size = Size(size.width, stroke))
    if (bottom) drawRect(color, topLeft = Offset(0f, size.height - stroke), size = Size(size.width, stroke))
}

/** The single raised-panel shadow: 0 1 2 rgba(17, 24, 39, 0.05). Apply before clip. */
fun Modifier.softShadow(cornerRadius: Dp): Modifier = drawBehind {
    drawRoundRect(
        color = AppColors.Shadow,
        topLeft = Offset(0f, 1.dp.toPx()),
        size = size,
        cornerRadius = CornerRadius(cornerRadius.toPx())
    )
}

/** A bordered panel with 12 dp corners. */
fun Modifier.panel(background: Color = AppColors.Background): Modifier {
    val shape = RoundedCornerShape(Radii.panel)
    return this.clip(shape).background(background).border(1.dp, AppColors.Border, shape)
}

@Composable
fun Eyebrow(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = AppColors.Accent,
    style: TextStyle = AppTheme.type.eyebrow
) {
    Text(text = text.uppercase(), style = style, color = color, modifier = modifier)
}

@Composable
fun SectionHeader(
    eyebrow: String,
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    titleMaxWidth: Dp = 760.dp
) {
    Column(modifier = modifier) {
        Eyebrow(eyebrow)
        Spacer(Modifier.height(12.dp))
        Text(
            text = title,
            style = AppTheme.type.h2,
            color = AppColors.TextPrimary,
            modifier = Modifier.widthIn(max = titleMaxWidth).semantics { heading() }
        )
        if (subtitle != null) {
            Spacer(Modifier.height(12.dp))
            Text(
                text = subtitle,
                style = AppTheme.type.bodyLarge.copy(lineHeight = AppTheme.type.bodySmall.lineHeight),
                color = AppColors.TextSecondary,
                modifier = Modifier.widthIn(max = 680.dp)
            )
        }
    }
}

/** A compact skill/technology label. Outlined tags sit on tinted bands. */
@Composable
fun Tag(
    text: String,
    modifier: Modifier = Modifier,
    outlined: Boolean = false,
    small: Boolean = false
) {
    val shape = RoundedCornerShape(Radii.tag)
    Text(
        text = text,
        style = if (small) AppTheme.type.tagSmall else AppTheme.type.tag,
        color = AppColors.TagText,
        maxLines = 1,
        modifier = modifier
            .clip(shape)
            .background(if (outlined) AppColors.Background else AppColors.TagFill)
            .then(if (outlined) Modifier.border(1.dp, AppColors.Border, shape) else Modifier)
            .padding(
                horizontal = if (small) 10.dp else 11.dp,
                vertical = if (small) 5.dp else 6.dp
            )
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TagList(
    tags: List<String>,
    modifier: Modifier = Modifier,
    outlined: Boolean = false,
    small: Boolean = false
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tags.forEach { Tag(it, outlined = outlined, small = small) }
    }
}

/**
 * Items separated by thin vertical dividers that wrap like a flow row. A divider
 * is drawn only between two items on the same line, never at a line end.
 */
@Composable
fun DividedFlowRow(
    items: List<String>,
    style: TextStyle,
    color: Color,
    modifier: Modifier = Modifier,
    dividerColor: Color = AppColors.BorderStrong,
    horizontalGap: Dp = 14.dp,
    verticalGap: Dp = 8.dp,
    dividerHeight: Dp = 18.dp
) {
    Layout(
        modifier = modifier,
        content = {
            items.forEach { Text(it, style = style, color = color) }
            repeat((items.size - 1).coerceAtLeast(0)) {
                Box(Modifier.size(width = 1.dp, height = dividerHeight).background(dividerColor))
            }
        }
    ) { measurables, constraints ->
        val count = items.size
        val looseConstraints = constraints.copy(minWidth = 0, minHeight = 0)
        val texts = measurables.take(count).map { it.measure(looseConstraints) }
        val dividers = measurables.drop(count).map { it.measure(looseConstraints) }
        val gap = horizontalGap.roundToPx()
        val lineGap = verticalGap.roundToPx()

        val textX = IntArray(count)
        val textLine = IntArray(count)
        val dividerX = IntArray(dividers.size) { -1 }
        val dividerLine = IntArray(dividers.size)
        var cursor = 0
        var line = 0
        texts.forEachIndexed { index, text ->
            if (index == 0) {
                cursor = text.width
            } else {
                val divider = dividers[index - 1]
                val needed = gap + divider.width + gap + text.width
                if (cursor + needed <= constraints.maxWidth) {
                    dividerX[index - 1] = cursor + gap
                    dividerLine[index - 1] = line
                    textX[index] = cursor + gap + divider.width + gap
                } else {
                    line += 1
                    textX[index] = 0
                }
                cursor = textX[index] + text.width
            }
            textLine[index] = line
        }

        val lineHeights = IntArray(line + 1)
        val lineWidths = IntArray(line + 1)
        texts.forEachIndexed { index, text ->
            val l = textLine[index]
            lineHeights[l] = maxOf(lineHeights[l], text.height)
            lineWidths[l] = maxOf(lineWidths[l], textX[index] + text.width)
        }
        val lineTops = IntArray(line + 1)
        for (l in 1..line) lineTops[l] = lineTops[l - 1] + lineHeights[l - 1] + lineGap
        val height = if (count == 0) 0 else lineTops[line] + lineHeights[line]
        val width = constraints.constrainWidth(lineWidths.maxOrNull() ?: 0)

        layout(width, constraints.constrainHeight(height)) {
            texts.forEachIndexed { index, text ->
                val l = textLine[index]
                text.placeRelative(textX[index], lineTops[l] + (lineHeights[l] - text.height) / 2)
            }
            dividers.forEachIndexed { index, divider ->
                if (dividerX[index] >= 0) {
                    val l = dividerLine[index]
                    divider.placeRelative(dividerX[index], lineTops[l] + (lineHeights[l] - divider.height) / 2)
                }
            }
        }
    }
}

/** Bulleted list whose dots align with the first line of each item. */
@Composable
fun BulletList(
    items: List<String>,
    style: TextStyle,
    color: Color,
    modifier: Modifier = Modifier,
    itemSpacing: Dp = 8.dp,
    bulletColor: Color = AppColors.TextMuted
) {
    val density = LocalDensity.current
    val lineHeight = with(density) { (style.fontSize.value * style.lineHeight.value).sp.toDp() }
    val dotSize = 5.dp
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(itemSpacing)) {
        items.forEach { item ->
            Row {
                Box(
                    modifier = Modifier
                        .padding(top = (lineHeight - dotSize) / 2, end = 12.dp)
                        .size(dotSize)
                        .clip(CircleShape)
                        .background(bulletColor)
                )
                Text(text = item, style = style, color = color)
            }
        }
    }
}

/** A tinted square tile holding an icon. */
@Composable
fun IconTile(
    icon: ImageVector,
    modifier: Modifier = Modifier,
    tileSize: Dp = 40.dp,
    iconSize: Dp = 20.dp
) {
    Box(
        modifier = modifier
            .size(tileSize)
            .clip(RoundedCornerShape(Radii.button))
            .background(AppColors.AccentTintSoft),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = null, tint = AppColors.Accent, modifier = Modifier.size(iconSize))
    }
}
