package com.adijr.todolist.ui.navigation

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.adijr.todolist.ui.theme.TidyTheme
import org.jetbrains.compose.resources.painterResource

private val PillWidth = 58.dp
private val PillHeight = 32.dp
private val ItemVerticalPadding = 2.dp

/**
 * How long the pill takes to glide to the selected tab.
 * Raise for slower, lower for snappier.
 */
private const val PILL_SLIDE_MILLIS = 400

@Composable
fun TidyBottomBar(
    selectedDestination: Destination,
    onDestinationSelect: (Destination) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = TidyTheme.colors
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.surface),
    ) {
        HorizontalDivider(color = colors.line)

        BoxWithConstraints(
            modifier = Modifier
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(
                    start = 12.dp,
                    end = 12.dp,
                    top = 8.dp,
                    bottom = 10.dp,
                ),
        ) {
            val density = LocalDensity.current
            val itemWidthPx = with(density) { (maxWidth / Destination.entries.size).toPx() }
            val pillWidthPx = with(density) { PillWidth.toPx() }

            val pillPosition by animateFloatAsState(
                targetValue = selectedDestination.ordinal.toFloat(),
                animationSpec = tween(
                    durationMillis = PILL_SLIDE_MILLIS,
                    easing = FastOutSlowInEasing,
                ),
            )
            Box(
                modifier = Modifier
                    .offset {
                        IntOffset(
                            x = (pillPosition * itemWidthPx + (itemWidthPx - pillWidthPx) / 2).toInt(),
                            y = ItemVerticalPadding.roundToPx(),
                        )
                    }.size(
                        width = PillWidth,
                        height = PillHeight,
                    )
                    .clip(RoundedCornerShape(PillHeight / 2))
                    .background(colors.segment),
            )

            Row(horizontalArrangement = Arrangement.SpaceBetween) {
                Destination.entries.forEach { destination ->
                    TidyBottomBarItem(
                        destination = destination,
                        isSelected = destination == selectedDestination,
                        onClick = { onDestinationSelect(destination) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun TidyBottomBarItem(
    destination: Destination,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = TidyTheme.colors
    val contentColor by animateColorAsState(if (isSelected) colors.ink else colors.muted)

    Column(
        modifier =
        modifier
            .selectable(
                selected = isSelected,
                onClick = onClick,
                role = Role.Tab,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            ).padding(vertical = ItemVerticalPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Box(
            modifier = Modifier.size(
                width = PillWidth,
                height = PillHeight,
            ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(destination.icon),
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(24.dp),
            )
        }
        Text(
            text = destination.label,
            color = contentColor,
            style = TidyTheme.typography.tabLabel,
        )
    }
}
