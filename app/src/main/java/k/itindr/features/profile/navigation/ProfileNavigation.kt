package k.itindr.features.profile.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import k.itindr.features.profile.ProfileScreen
import ru.k.core_navigation.navigation.Screen

fun NavGraphBuilder.profileNavigation(navigateToEdit: () -> Unit) {
    composable<Screen.Profile> {
        ProfileScreen {
            navigateToEdit()
        }
    }
}
