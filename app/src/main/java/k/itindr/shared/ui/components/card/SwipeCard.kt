package k.itindr.shared.ui.components.card

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import k.itindr.theme.GreenColor
import k.itindr.theme.RedColor
import kotlinx.coroutines.launch

@Composable
inline fun SwipeCard(
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.large,
    crossinline onSwipeRight: () -> Unit,
    crossinline onSwipeLeft: () -> Unit,
    content: @Composable (BoxScope.() -> Unit),
) {
    val scope = rememberCoroutineScope()
    val offsetX = remember { Animatable(0f) }

    val horizontalSwipeThreshold = 250f

    var horizontalSwipeProgress by remember { mutableFloatStateOf(0f) }

    val overlayColor by animateColorAsState(
        targetValue = when {
            horizontalSwipeProgress > 0.15f -> GreenColor.copy(0.2f)
            horizontalSwipeProgress < -0.15f -> RedColor.copy(0.2f)
            else -> Color.Transparent
        },
        animationSpec = tween(800),
        label = "Overlay color",
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .clip(shape)
            .graphicsLayer {
                translationX = offsetX.value
                rotationZ = offsetX.value / 25
            }
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onHorizontalDrag = { change, dragAmount ->
                        change.consume()
                        scope.launch {
                            offsetX.snapTo(offsetX.value + dragAmount)
                            horizontalSwipeProgress =
                                (offsetX.value / horizontalSwipeThreshold).coerceIn(-1f, 1f)
                        }
                    },
                    onDragEnd = {
                        scope.launch {
                            if (offsetX.value > horizontalSwipeThreshold) {
                                offsetX.animateTo(1000f, tween(300))
                                onSwipeRight()
                                offsetX.snapTo(0f)
                            } else if (offsetX.value < -horizontalSwipeThreshold) {
                                offsetX.animateTo(-1000f, tween(300))
                                onSwipeLeft()
                                offsetX.snapTo(0f)
                            } else {
                                offsetX.animateTo(0f)
                            }
                            horizontalSwipeProgress = 0f
                        }
                    },
                )
            },
    ) {
        content()
        AnimatedVisibility(
            visible = horizontalSwipeProgress != 0f,
            enter = fadeIn(),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(overlayColor),
            )
        }
    }
}
