package k.itindr.feature.flow

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.junit4.ComposeContentTestRule
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeUp
import androidx.test.ext.junit.runners.AndroidJUnit4
import k.itindr.features.flow.FlowScreen
import k.itindr.features.flow.FlowScreenTestTag
import k.itindr.theme.ITindrTheme
import org.junit.Assert.assertNotEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
internal class FlowScreenUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private fun ComposeContentTestRule.setContentForFlow() {
        setContent {
            ITindrTheme {
                FlowScreen()
            }
        }
    }

    @Before
    fun before() {
        composeTestRule.setContentForFlow()
    }

    @Test
    fun testMainFlowScreenHasContent() {
        with(composeTestRule) {
            onNodeWithTag(FlowScreenTestTag.FLOW_ITEM_IMAGE).assertIsDisplayed()
            onNodeWithTag(FlowScreenTestTag.FLOW_ITEM_NAME).assertIsDisplayed()
            onNodeWithTag(FlowScreenTestTag.FLOW_ITEM_INTERESTS).assertIsDisplayed()
            onNodeWithTag(FlowScreenTestTag.FLOW_ITEM_DESCRIPTION).assertIsNotDisplayed()
        }
    }

    @Test
    fun testDescriptionVisibleAfterVerticalScroll() {
        with(composeTestRule) {
            onNodeWithTag(FlowScreenTestTag.FLOW_ITEM_DESCRIPTION).assertIsNotDisplayed()
            onNodeWithTag(FlowScreenTestTag.VERTICAL_SWIPE_CONTAINER)
                .performTouchInput {
                    swipeUp(durationMillis = 300)
                }
            onNodeWithTag(FlowScreenTestTag.FLOW_ITEM_DESCRIPTION).assertIsDisplayed()
        }
    }

    @Test
    fun testDislikeButtonChangeContent() {
        with(composeTestRule) {
            val firstName = onNodeWithTag(FlowScreenTestTag.FLOW_ITEM_NAME)
                .fetchSemanticsNode().config.getOrNull(SemanticsProperties.Text)

            onNodeWithTag(FlowScreenTestTag.FLOW_ITEM_DISLIKE_BUTTON).performClick()

            val secondName = onNodeWithTag(FlowScreenTestTag.FLOW_ITEM_NAME)
                .fetchSemanticsNode().config.getOrNull(SemanticsProperties.Text)

            assertNotEquals(secondName, firstName)
        }
    }
}
