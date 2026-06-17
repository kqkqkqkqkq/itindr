package k.itindr.features.flow.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import k.itindr.features.flow.FlowScreen
import ru.k.core_navigation.navigation.PersonUio
import ru.k.core_navigation.navigation.Screen

fun NavGraphBuilder.flowNavigation(
    navigateToMatch: (PersonUio, PersonUio) -> Unit,
) {
    composable<Screen.Flow> {
        FlowScreen(navigateToMatch)
    }
}
