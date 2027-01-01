package com.maxrave.simpmusic.ui.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.maxrave.simpmusic.ui.theme.LocalIsAmoled
import com.maxrave.simpmusic.ui.theme.LocalIsDarkTheme
import com.maxrave.simpmusic.ui.theme.SoiShapes
import com.maxrave.simpmusic.ui.theme.displayFontFamily
import com.maxrave.simpmusic.ui.theme.monoFontFamily
import org.jetbrains.compose.resources.painterResource
import simpmusic.composeapp.generated.resources.Res
import simpmusic.composeapp.generated.resources.mithila_backdrop
import kotlin.math.hypot

// Matches Stitch Home reference: image_1.png (896×1200) at w-80 (320dp), -top-6 (-24dp), -right-14 (+56dp).
private val MITHILA_ARTWORK_WIDTH = 320.dp
private const val MITHILA_ASPECT_RATIO = 896f / 1200f
private val MITHILA_OFFSET_X = 56.dp
private val MITHILA_OFFSET_Y = (-24).dp

/**
 * Ambient full-screen backdrop blending the subtle Mithila singing-woman artwork into the active
 * Songs of India theme surface. Automatically softens opacity in Light mode and stays pure black
 * friendly in AMOLED mode so UI typography and album artwork remain crisp and legible.
 */
@Composable
fun MithilaBackdrop(
    modifier: Modifier = Modifier,
    artworkAlpha: Float? = null,
    content: @Composable BoxScope.() -> Unit,
) {
    val isDark = LocalIsDarkTheme.current
    val isAmoled = LocalIsAmoled.current
    val baseColor = MaterialTheme.colorScheme.background
    val effectiveAlpha =
        artworkAlpha ?: when {
            isAmoled -> 0.20f
            isDark -> 0.30f
            else -> 0.15f
        }

    Box(
        modifier =
            modifier
                .fillMaxSize()
                .background(baseColor)
                .clipToBounds(),
    ) {
        Image(
            painter = painterResource(Res.drawable.mithila_backdrop),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alignment = Alignment.TopCenter,
            modifier =
                Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = MITHILA_OFFSET_X, y = MITHILA_OFFSET_Y)
                    .width(MITHILA_ARTWORK_WIDTH)
                    .aspectRatio(MITHILA_ASPECT_RATIO)
                    .alpha(effectiveAlpha)
                    .graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }
                    .drawWithContent {
                        drawContent()
                        val center = Offset(size.width * 0.65f, size.height * 0.40f)
                        val dx = maxOf(center.x, size.width - center.x)
                        val dy = maxOf(center.y, size.height - center.y)
                        val radius = hypot(dx, dy)
                        drawRect(
                            brush =
                                Brush.radialGradient(
                                    0.00f to Color.Black,
                                    0.25f to Color.Black,
                                    0.63f to Color.Transparent,
                                    center = center,
                                    radius = radius,
                                ),
                            blendMode = BlendMode.DstIn,
                        )
                    },
        )
        content()
    }
}

/**
 * Translucent glassmorphic surface card with a hairline outline border matching the Songs of
 * India Premium design system.
 */
@Composable
fun SoiGlassCard(
    modifier: Modifier = Modifier,
    shape: Shape = SoiShapes.large,
    containerAlpha: Float? = null,
    borderAlpha: Float = 0.35f,
    tonalColor: Color = MaterialTheme.colorScheme.surfaceContainer,
    onClick: (() -> Unit)? = null,
    contentPadding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    val isDark = LocalIsDarkTheme.current
    val fillAlpha = containerAlpha ?: if (isDark) 0.72f else 0.86f
    val border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = borderAlpha))
    val container = tonalColor.copy(alpha = fillAlpha)

    if (onClick != null) {
        Surface(
            onClick = onClick,
            modifier = modifier,
            shape = shape,
            color = container,
            border = border,
        ) {
            Column(
                modifier = Modifier.padding(contentPadding),
                content = content,
            )
        }
    } else {
        Surface(
            modifier = modifier,
            shape = shape,
            color = container,
            border = border,
        ) {
            Column(
                modifier = Modifier.padding(contentPadding),
                content = content,
            )
        }
    }
}

/**
 * Editorial section header pairing Playfair Display heading typography with an optional Antique
 * Gold trailing action link.
 */
@Composable
fun SoiSectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            fontFamily = displayFontFamily(),
            fontWeight = FontWeight.SemiBold,
            fontSize = 22.sp,
            lineHeight = 28.sp,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
        )
        if (!actionLabel.isNullOrBlank() && onActionClick != null) {
            Text(
                text = actionLabel,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                maxLines = 1,
                modifier =
                    Modifier
                        .clip(SoiShapes.full)
                        .clickable(onClick = onActionClick)
                        .padding(horizontal = 8.dp, vertical = 4.dp),
            )
        }
    }
}

/**
 * Pill-shaped segmented control for discrete selectors such as Audio Quality and Crossfade.
 */
@Composable
fun SoiSegmentedControl(
    options: List<String>,
    selectedIndex: Int,
    onOptionSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = SoiShapes.full,
        color = MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.85f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            options.forEachIndexed { index, label ->
                val selected = index == selectedIndex
                val bgColor by animateColorAsState(
                    targetValue = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent,
                    animationSpec = tween(durationMillis = 120),
                )
                val fgColor by animateColorAsState(
                    targetValue =
                        if (selected) {
                            MaterialTheme.colorScheme.onPrimary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                    animationSpec = tween(durationMillis = 120),
                )
                Box(
                    contentAlignment = Alignment.Center,
                    modifier =
                        Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(percent = 50))
                            .background(bgColor)
                            .clickable { onOptionSelected(index) }
                            .padding(vertical = 8.dp, horizontal = 6.dp),
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall,
                        color = fgColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

/**
 * Tabular monospace text for track durations, elapsed timecodes, and ranked counts.
 */
@Composable
fun SoiDurationText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    fontSize: TextUnit = 12.sp,
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        fontSize = fontSize,
        lineHeight = 14.sp,
        letterSpacing = 0.2.sp,
        fontFamily = monoFontFamily(),
        fontWeight = FontWeight.Normal,
        style = LocalTextStyle.current.copy(fontFeatureSettings = "tnum"),
        maxLines = 1,
    )
}
