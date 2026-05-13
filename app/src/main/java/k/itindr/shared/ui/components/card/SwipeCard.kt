@file:Suppress("MagicNumber")
package k.itindr.shared.ui.components.card

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import ru.k.core_ui.theme.GreenColor
import ru.k.core_ui.theme.RedColor

@Composable
inline fun SwipeCard(
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.large,
    crossinline onSwipeRight: () -> Unit,
    crossinline onSwipeLeft: () -> Unit,
    content: @Composable (BoxScope.() -> Unit),
) {
    var offsetX by remember { mutableFloatStateOf(0f) }
    val position by animateFloatAsState(
        targetValue = offsetX,
        animationSpec = tween(300),
    )

    val horizontalSwipeThreshold = 250f
    val rotationThreshold = 30

    var horizontalSwipeProgress by remember { mutableFloatStateOf(0f) }

    val overlayColor by animateColorAsState(
        targetValue = when {
            horizontalSwipeProgress > 0.1f -> GreenColor.copy(0.25f)
            horizontalSwipeProgress < -0.1f -> RedColor.copy(0.25f)
            else -> Color.Transparent
        },
        animationSpec = tween(500),
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .clip(shape)
            .graphicsLayer {
                translationX = position
                rotationZ = position / rotationThreshold
            }
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onHorizontalDrag = { change, dragAmount ->
                        change.consume()
                        offsetX += dragAmount
                        horizontalSwipeProgress =
                            (offsetX / horizontalSwipeThreshold).coerceIn(-1f, 1f)
                    },
                    onDragEnd = {
                        if (offsetX > horizontalSwipeThreshold) {
                            onSwipeRight()
                        } else if (offsetX < -horizontalSwipeThreshold) {
                            onSwipeLeft()
                        }
                        offsetX = 0f
                        horizontalSwipeProgress = 0f
                    },
                )
            },
    ) {
        content()
        AnimatedVisibility(horizontalSwipeProgress != 0f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(overlayColor),
            )
        }
    }
}
