package ru.k.core_navigation.navigation

import kotlinx.serialization.Serializable
import ru.k.core_navigation.R

@Serializable
sealed class Screen {

    @Serializable
    data class PeopleDetails(val id: Int) : Screen()

    @Serializable
    data class Chat(val id: String) : Screen()

    @Serializable
    data object EditProfile : Screen()

    @Serializable
    data class Match(
        val currentPerson: PersonUio,
        val matchedPerson: PersonUio,
    ) : Screen()

    @Serializable
    data object Flow : Screen(), BottomNavigationScreen {
        override val titleResId: Int = R.string.flow_screen_name
        override val iconResId: Int = R.drawable.ic_flow
    }

    @Serializable
    data object People : Screen(), BottomNavigationScreen {
        override val titleResId = R.string.people_screen_name
        override val iconResId = R.drawable.ic_people
    }

    @Serializable
    data object Chats : Screen(), BottomNavigationScreen {
        override val titleResId = R.string.chats_screen_name
        override val iconResId = R.drawable.ic_chat
    }

    @Serializable
    data object Profile : Screen(), BottomNavigationScreen {
        override val titleResId = R.string.profile_screen_name
        override val iconResId = R.drawable.ic_profile
    }
}
