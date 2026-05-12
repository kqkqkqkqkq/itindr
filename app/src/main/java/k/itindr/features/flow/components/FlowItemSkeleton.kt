@file:Suppress("MagicNumber")
package k.itindr.features.flow.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import k.itindr.features.flow.FlowScreenTestTag
import k.itindr.shared.ui.components.skeleton.shimmerLoading

@Composable
fun FlowItemSkeleton() {
    Box(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .clip(MaterialTheme.shapes.large)
            .shimmerLoading(1500f, 3000)
            .fillMaxSize()
            .testTag(FlowScreenTestTag.FLOW_ITEM_SKELETON),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.Start,
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .shimmerLoading(durationMillis = 3000)
                        .weight(1f)
                        .height(56.dp),
                )
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .shimmerLoading(durationMillis = 3000)
                        .weight(1f)
                        .height(56.dp),
                )
            }
        }
    }
}
