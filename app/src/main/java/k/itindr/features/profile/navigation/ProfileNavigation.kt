package k.itindr.features.profile.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import k.itindr.features.profile.ProfileScreen
import k.itindr.navigation.Screen

fun NavGraphBuilder.bottomProfileNavigation(navigateToEdit: () -> Unit) {
    composable<Screen.Profile> {
        ProfileScreen {
            navigateToEdit()
        }
    }
}
