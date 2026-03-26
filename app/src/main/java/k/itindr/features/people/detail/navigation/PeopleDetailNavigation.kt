package k.itindr.features.people.detail.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import k.itindr.features.people.detail.PeopleDetailScreen
import k.itindr.navigation.Screen

fun NavGraphBuilder.peopleDetailScreen(navigateBack: () -> Unit) {
    composable<Screen.PeopleDetails> {
        PeopleDetailScreen(it.toRoute<Screen.PeopleDetails>().id) {
            navigateBack()
        }
    }
}
