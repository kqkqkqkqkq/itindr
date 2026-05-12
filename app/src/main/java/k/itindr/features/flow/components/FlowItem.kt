@file:Suppress("MagicNumber")
package k.itindr.features.flow.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import k.itindr.R
import k.itindr.features.flow.FlowScreenTestTag
import k.itindr.mock.flow.PeopleUi
import k.itindr.shared.ui.components.card.SwipeCard
import k.itindr.shared.ui.components.chip.InterestChip
import ru.k.core_ui.theme.BlackColor
import ru.k.core_ui.theme.GreenColor
import ru.k.core_ui.theme.RedColor
import ru.k.core_ui.theme.WhiteColor

@Composable
internal fun FlowItem(
    currentUser: PersonUio,
    onLike: () -> Unit,
    onDislike: () -> Unit,
) {
    var offsetY by remember { mutableFloatStateOf(0f) }

    val swipeTarget = 0.2f
    val verticalSwipeTrashHold = 120f

    val verticalSwipeProgress by animateFloatAsState(
        targetValue = (-offsetY / verticalSwipeTrashHold).coerceIn(0f, 1f),
        animationSpec = tween(200),
    )

    val overlayAlpha by animateFloatAsState(
        targetValue = verticalSwipeProgress,
        animationSpec = tween(200),
    )

    LaunchedEffect(currentUser) {
        offsetY = 0f
    }

    SwipeCard(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .testTag(FlowScreenTestTag.FLOW_ITEM_SWIPE_CARD),
        onSwipeRight = onLike,
        onSwipeLeft = onDislike,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectVerticalDragGestures { _, dragAmount ->
                        offsetY += dragAmount
                    }
                }
                .testTag(FlowScreenTestTag.VERTICAL_SWIPE_CONTAINER),
        ) {
            // TODO(prod: pull image from real source)
            Image(
                painter = painterResource(currentUser.picture),
                contentDescription = "User portrait picture",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .testTag(FlowScreenTestTag.FLOW_ITEM_IMAGE),
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                BlackColor.copy(0f),
                                BlackColor.copy(overlayAlpha),
                            ),
                        ),
                    ),
            )
        }
        SwipeIndicator(
            verticalSwipeProgress = verticalSwipeProgress,
            swipeTarget = swipeTarget,
            modifier = Modifier
                .padding(end = 8.dp)
                .align(Alignment.CenterEnd),
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.Start,
        ) {
            Column(
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.Start,
            ) {
                Text(
                    text = currentUser.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    modifier = Modifier.testTag(FlowScreenTestTag.FLOW_ITEM_NAME),
                )
                FlowRow(
                    modifier = Modifier.testTag(FlowScreenTestTag.FLOW_ITEM_INTERESTS),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    itemVerticalAlignment = Alignment.Top,
                ) {
                    currentUser.interests.forEach { interest ->
                        InterestChip(interest)
                    }
                }
                AnimatedVisibility(verticalSwipeProgress > swipeTarget) {
                    Text(
                        text = currentUser.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .heightIn(max = 256.dp)
                            .testTag(FlowScreenTestTag.FLOW_ITEM_DESCRIPTION),
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Button(
                    onClick = onDislike,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RedColor,
                        contentColor = WhiteColor,
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .testTag(FlowScreenTestTag.FLOW_ITEM_DISLIKE_BUTTON),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_close),
                        contentDescription = "Close icon",
                        modifier = Modifier.size(24.dp),
                    )
                }
                Button(
                    onClick = onLike,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GreenColor,
                        contentColor = WhiteColor,
                    ),
                    shape = CircleShape,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .testTag(FlowScreenTestTag.FLOW_ITEM_LIKE_BUTTON),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_heart),
                        contentDescription = "Like icon",
                        modifier = Modifier.size(24.dp),
                    )
                }
            }
        }
    }
}
