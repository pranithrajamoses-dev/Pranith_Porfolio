package components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import model.MetricBadgeData
import theme.BgElevated
import theme.BgSurface
import theme.BorderActive
import theme.BorderSubtle
import theme.BrandPrimary
import theme.BrandSecondary
import theme.BrandSecondaryMuted
import theme.Corners
import theme.Spacing
import theme.TextMuted
import theme.TextPrimary
import theme.TextSecondary

@Composable
fun MonogramBadge(
    modifier: Modifier = Modifier,
    size: Dp = 42.dp
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(Corners.button))
            .background(BgSurface)
            .border(1.5.dp, BrandPrimary, RoundedCornerShape(Corners.button)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "PRM",
            color = BrandPrimary,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace
        )
    }
}

@Composable
fun MetricBadge(
    data: MetricBadgeData,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(Corners.button))
            .background(if (data.isHighlighted) BrandSecondaryMuted else BgSurface)
            .border(
                1.dp,
                if (data.isHighlighted) BrandSecondary else BorderSubtle,
                RoundedCornerShape(Corners.button)
            )
            .padding(horizontal = Spacing.md, vertical = Spacing.sm)
    ) {
        Column {
            Text(
                text = data.value,
                color = if (data.isHighlighted) BrandSecondary else TextPrimary,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = data.label,
                color = TextSecondary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal
            )
        }
    }
}

@Composable
fun TechChip(
    text: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(Corners.badge))
            .background(BgElevated)
            .border(1.dp, BorderSubtle, RoundedCornerShape(Corners.badge))
            .padding(horizontal = 10.dp, vertical = 5.dp)
    ) {
        Text(
            text = text,
            color = TextSecondary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            fontFamily = FontFamily.Monospace
        )
    }
}

@Composable
fun SectionHeader(
    eyebrow: String,
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(6.dp, 16.dp)
                    .background(BrandPrimary, RoundedCornerShape(2.dp))
            )
            Spacer(modifier = Modifier.width(Spacing.xs))
            Text(
                text = eyebrow.uppercase(),
                color = BrandPrimary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp,
                fontFamily = FontFamily.Monospace
            )
        }
        Spacer(modifier = Modifier.height(Spacing.xs))
        Text(
            text = title,
            color = TextPrimary,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.semantics { heading() }
        )
        if (subtitle != null) {
            Spacer(modifier = Modifier.height(Spacing.xs))
            Text(
                text = subtitle,
                color = TextSecondary,
                fontSize = 15.sp,
                lineHeight = 22.sp
            )
        }
    }
}
