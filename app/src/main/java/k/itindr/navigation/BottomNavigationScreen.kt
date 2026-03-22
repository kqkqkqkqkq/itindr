package k.itindr.navigation

import k.itindr.R
import kotlinx.serialization.Serializable

@Serializable
sealed class BottomNavigationScreen(
    val titleResId: Int,
    val iconResId: Int,
) {
    @Serializable
    data object Flow : BottomNavigationScreen(
        titleResId = R.string.flow_screen_name,
        iconResId = R.drawable.ic_flow,
    )

    @Serializable
    data object People : BottomNavigationScreen(
        titleResId = R.string.people_screen_name,
        iconResId = R.drawable.ic_people,
    )

    @Serializable
    data object Chats : BottomNavigationScreen(
        titleResId = R.string.chats_screen_name,
        iconResId = R.drawable.ic_chat,
    )

    @Serializable
    data object Profile : BottomNavigationScreen(
        titleResId = R.string.profile_screen_name,
        iconResId = R.drawable.ic_profile,
    )
}
