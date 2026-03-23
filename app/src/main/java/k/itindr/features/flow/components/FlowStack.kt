package k.itindr.features.flow.components

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import k.itindr.mock.flow.FlowCardUi

// TODO(show next candidate in the stack)

@Composable
inline fun FlowStack(
    users: List<FlowCardUi>,
    onEmptyList: @Composable (() -> Unit),
) {
    val liked = mutableListOf<FlowCardUi>()
    val disliked = mutableListOf<FlowCardUi>()

    val usersFlow = remember { users.toMutableList() }
    var currentIndex by remember { mutableIntStateOf(0) }

    if (currentIndex < usersFlow.size) {
        FlowItem(
            currentUser = usersFlow[currentIndex],
            onLike = {
                liked.add(usersFlow[currentIndex])
                if (currentIndex < usersFlow.size - 1) {
                    currentIndex++
                } else {
                    currentIndex = usersFlow.size
                }
                Log.i("LIKED", "$liked")
            },
            onDislike = {
                disliked.add(usersFlow[currentIndex])
                if (currentIndex < usersFlow.size - 1) {
                    currentIndex++
                } else {
                    currentIndex = usersFlow.size
                }
                Log.i("DISLIKED", "$disliked")
            },
        )
    } else {
        onEmptyList()
    }
}
