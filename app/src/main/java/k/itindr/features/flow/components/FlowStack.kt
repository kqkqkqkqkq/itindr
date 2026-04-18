package k.itindr.features.flow.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import k.itindr.features.flow.models.PersonUio

// TODO(show next candidate in the stack)

@Composable
inline fun FlowStack(
    users: List<PersonUio>,
    crossinline onUserLike: (PersonUio) -> Unit,
    crossinline onUserDislike: (PersonUio) -> Unit,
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
