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
        startDestination = BottomNavigationScreen.Flow
    ) {
        composable<BottomNavigationScreen.Flow> {
            FlowScreen()
        }
        composable<BottomNavigationScreen.People> {
            PeopleScreen()
        }
        composable<BottomNavigationScreen.Chats> {
            ChatsScreen()
        }
        composable<BottomNavigationScreen.Profile> {
            ProfileScreen()
        }
    }
}
