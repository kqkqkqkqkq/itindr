package k.itindr.features.people.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import k.itindr.features.people.PeopleScreen
import ru.k.core_navigation.navigation.Screen

fun NavGraphBuilder.peopleNavigation(navigateToDetails: (String) -> Unit) {
    composable<Screen.People> {
        PeopleScreen { id ->
            navigateToDetails(id)
        }
    }
}
