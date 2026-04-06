package k.itindr.navigation

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import k.itindr.MainActivity
import k.itindr.features.flow.FlowScreenTestTag
import k.itindr.features.people.PeopleScreenTestTag
import k.itindr.shared.ui.components.navbar.BottomNavigationTestTag
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
internal class BottomNavigationUiTest {

    @get:Rule
    val activityRule = createAndroidComposeRule<MainActivity>()

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun testBottomNavigation() {
        with(activityRule) {
            waitUntilNodeCount(
                hasTestTag(FlowScreenTestTag.MAIN_CONTAINER),
                count = 1,
                timeoutMillis = 5000,
            )
            onNodeWithTag(FlowScreenTestTag.MAIN_CONTAINER, true).assertIsDisplayed()
            onNodeWithTag(
                Screen.People::class.java.simpleName + BottomNavigationTestTag.BOTTOM_NAVIGATION,
                true,
            )
                .assertIsDisplayed()
                .performClick()
            waitUntilNodeCount(
                hasTestTag(PeopleScreenTestTag.MAIN_CONTAINER),
                count = 1,
                timeoutMillis = 5000,
            )
            onNodeWithTag(FlowScreenTestTag.MAIN_CONTAINER, true).assertDoesNotExist()
            onNodeWithTag(PeopleScreenTestTag.MAIN_CONTAINER, true).assertIsDisplayed()
        }
    }
}
