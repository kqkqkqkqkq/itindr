package k.itindr.features.flow.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import k.itindr.mock.flow.PeopleUi

// TODO(show next candidate in the stack)

@Composable
inline fun FlowStack(
    users: List<PeopleUi>,
    crossinline onUserLike: (PeopleUi) -> Unit,
    crossinline onUserDislike: (PeopleUi) -> Unit,
    onEmptyList: @Composable (() -> Unit),
) {
    var currentIndex by remember { mutableIntStateOf(0) }

    if (currentIndex < users.size) {
        FlowItem(
            currentUser = users[currentIndex],
            onLike = {
                onUserLike(users[currentIndex])
                currentIndex++
            },
            onDislike = {
                onUserDislike(users[currentIndex])
                currentIndex++
            },
        )
    } else {
        onEmptyList()
    }
}
