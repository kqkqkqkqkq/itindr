package k.itindr.features.flow.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import k.itindr.features.flow.FlowScreen
import k.itindr.navigation.Screen

fun NavGraphBuilder.bottomFlowNavigation() {
    composable<Screen.Flow> {
        FlowScreen()
    }
}
