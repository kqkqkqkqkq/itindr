@file:Suppress("MagicNumber")
package k.itindr.features.flow.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import ru.k.core_ui.theme.BlackColor
import ru.k.core_ui.theme.WhiteColor

@Composable
internal fun SwipeIndicator(
    verticalSwipeProgress: Float,
    swipeTarget: Float,
    modifier: Modifier = Modifier,
) {
    val indicatorWidth = 4.dp
    val indicatorHeight = 120.dp
    val pagerHeight = 24.dp

    val pagerTop = 0.dp
    val pagerBottom = indicatorHeight - pagerHeight

    val targetPosition = when {
        verticalSwipeProgress < swipeTarget -> pagerTop
        else -> pagerBottom
    }

    val position by animateDpAsState(targetPosition, tween(600))

    Box(
        modifier = modifier
            .clip(CircleShape)
            .width(indicatorWidth)
            .height(indicatorHeight)
            .background(BlackColor.copy(0.5f))
    ) {
        Box(
            modifier = Modifier
                .padding(top = position)
                .clip(CircleShape)
                .fillMaxWidth()
                .height(pagerHeight)
                .background(WhiteColor)
        )
    }
}
