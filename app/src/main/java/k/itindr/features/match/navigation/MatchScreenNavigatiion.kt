package k.itindr.features.match.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import k.itindr.features.match.MatchScreen
import ru.k.core_navigation.navigation.Screen

fun NavGraphBuilder.matchScreen() {
    composable<Screen.Match> {
        MatchScreen()
    }
}
