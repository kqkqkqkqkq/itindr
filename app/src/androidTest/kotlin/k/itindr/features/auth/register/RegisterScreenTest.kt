package k.itindr.features.auth.register

import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import k.itindr.AuthActivity
import k.itindr.features.auth.start.StartScreen
import org.junit.Rule
import org.junit.Test

class RegisterScreenTest : TestCase() {

    @get:Rule
    val activityRule = ActivityScenarioRule(AuthActivity::class.java)

    @Test
    fun navigateBackToStartByButton() = run {
        step("1") {
            StartScreen.registerButton.click()
        }
        step("2. Press back button") {
            RegisterScreen.backButton.click()
        }
        step("3. StartScreen is visible") {
            StartScreen {
                loginButton {
                    isDisplayed()
                }
            }
        }
    }

    @Test
    fun navigateBackToStartBySystemButton() = run {
        step("1. Open the register screen") {
            StartScreen.registerButton.click()
        }
        step("2. Press the back button") {
            device.uiDevice.pressBack()
        }
        step("3. The StartScreen is visible") {
            StartScreen {
                loginButton {
                    isDisplayed()
                }
            }
        }
    }
}
