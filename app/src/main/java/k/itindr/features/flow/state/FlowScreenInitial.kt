@file:Suppress("MagicNumber")
package k.itindr.features.flow.state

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
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import k.itindr.shared.ui.components.navbar.NAVIGATION_BAR_HEIGHT
import k.itindr.shared.ui.components.navbar.NAVIGATION_BAR_PADDING
import ru.k.core_ui.components.skeleton.shimmerLoading

@Composable
internal fun FlowScreenInitial() {
    Scaffold(
        containerColor = Color.Transparent,
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(
                    top = padding.calculateTopPadding(),
                    bottom = 24.dp + NAVIGATION_BAR_HEIGHT + NAVIGATION_BAR_PADDING,
                    start = 24.dp,
                    end = 24.dp,
                )
                .padding(padding)
                .clip(MaterialTheme.shapes.large)
                .shimmerLoading(1500f, 3000)
                .fillMaxSize(),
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
}
