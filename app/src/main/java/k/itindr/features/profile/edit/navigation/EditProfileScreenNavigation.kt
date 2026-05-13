package k.itindr.features.profile.edit.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import k.itindr.features.profile.edit.EditProfileScreen
import ru.k.core_navigation.navigation.Screen

fun NavGraphBuilder.editProfileScreen(navigateBack: () -> Unit) {
    composable<Screen.EditProfile> {
        EditProfileScreen {
            navigateBack()
        }
    }
}
