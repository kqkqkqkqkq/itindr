package k.itindr.features.people.detail.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import k.itindr.features.people.detail.PeopleDetailScreen
import k.itindr.navigation.Screen

fun NavGraphBuilder.peopleDetailScreen(navigateBack: () -> Unit) {
    composable<Screen.PeopleDetails> {
        PeopleDetailScreen(requireNotNull(it.arguments?.getInt("id"))) {
            navigateBack()
        }
    }
}
