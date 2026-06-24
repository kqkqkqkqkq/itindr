package k.itindr.features.people.detail.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import k.itindr.features.people.detail.PeopleDetailScreen
import ru.k.core_navigation.navigation.Screen

fun NavGraphBuilder.peopleDetailScreen(
    navigateBack: () -> Unit,
    navigateToMatch: (String) -> Unit,
) {
    composable<Screen.PeopleDetails> {
        PeopleDetailScreen(
            id = it.toRoute<Screen.PeopleDetails>().id,
            onNavigateBack = navigateBack,
            onNavigateToMatch = navigateToMatch,
        )
    }
}
