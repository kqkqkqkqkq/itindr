package k.itindr.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import k.itindr.features.chats.ChatsScreen
import k.itindr.features.flow.FlowScreen
import k.itindr.features.people.PeopleScreen
import k.itindr.features.profile.ProfileScreen

@Composable
fun BottomNavGraph(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = BottomNavigationScreen.Flow.route
    ) {
        composable(BottomNavigationScreen.Flow.route) {
            FlowScreen()
        }
        composable(BottomNavigationScreen.People.route) {
            PeopleScreen()
        }
        composable(BottomNavigationScreen.Chats.route) {
            ChatsScreen()
        }
        composable(BottomNavigationScreen.Profile.route) {
            ProfileScreen()
        }
    }
}
