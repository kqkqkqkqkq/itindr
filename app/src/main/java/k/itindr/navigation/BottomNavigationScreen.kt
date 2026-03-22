package k.itindr.navigation

import k.itindr.R

sealed class BottomNavigationScreen(
    val route: String,
    val titleResId: Int,
    val iconResId: Int,
) {
    object Flow : BottomNavigationScreen(
        route = "FLOW",
        titleResId = R.string.flow_screen_name,
        iconResId = R.drawable.ic_flow,
    )

    object People : BottomNavigationScreen(
        route = "PEOPLE",
        titleResId = R.string.people_screen_name,
        iconResId = R.drawable.ic_people,
    )

    object Chats : BottomNavigationScreen(
        route = "CHATS",
        titleResId = R.string.chats_screen_name,
        iconResId = R.drawable.ic_chat,
    )

    object Profile : BottomNavigationScreen(
        route = "PROFILE",
        titleResId = R.string.profile_screen_name,
        iconResId = R.drawable.ic_profile,
    )
}
