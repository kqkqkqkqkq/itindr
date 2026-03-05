package k.itindr.features.auth.start

import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import k.itindr.AuthActivity
import org.junit.Rule
import org.junit.Test


class StartScreenTest : TestCase() {

    @get:Rule
    val activityRule = ActivityScenarioRule(AuthActivity::class.java)

    @Test
    fun testButtons() = run {
        StartScreen {
            step("Click Register button") {
                registerButton.click()
            }
        }
    }
}
