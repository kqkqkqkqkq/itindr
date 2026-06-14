package k.itindr.features.match.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import k.itindr.features.match.MatchScreen
import ru.k.core_navigation.navigation.Screen

fun NavGraphBuilder.matchScreen(
    navigateToNewChat: (String) -> Unit,
) {
    composable<Screen.Match> {
        MatchScreen(
            currentUser = it.toRoute<Screen.Match>().currentPerson,
            matchedPerson = it.toRoute<Screen.Match>().matchedPerson,
            navigateToNewChat = navigateToNewChat,
        )
    }
}
