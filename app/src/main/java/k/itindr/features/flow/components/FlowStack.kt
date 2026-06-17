package k.itindr.features.flow.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import ru.k.core_navigation.navigation.PersonUio

@Composable
internal inline fun FlowStack(
    currentIndex: Int,
    users: List<PersonUio>,
    crossinline onUserLike: (PersonUio) -> Unit,
    crossinline onUserDislike: (PersonUio) -> Unit,
    onEmptyList: @Composable (() -> Unit),
) {
    if (currentIndex < users.size) {
        FlowItem(
            currentUser = users[currentIndex],
            onLike = {
                onUserLike(users[currentIndex])
            },
            onDislike = {
                onUserDislike(users[currentIndex])
            },
        )
    } else {
        onEmptyList()
    }
}
