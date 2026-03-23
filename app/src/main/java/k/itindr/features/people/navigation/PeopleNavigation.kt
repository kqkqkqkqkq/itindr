package k.itindr.features.people.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import k.itindr.features.people.PeopleScreen
import k.itindr.navigation.Screen

fun NavGraphBuilder.bottomPeopleNavigation(navigateToDetails: (Int) -> Unit) {
    composable<Screen.People> {
        PeopleScreen { id ->
            navigateToDetails(id)
        }
    }
}
