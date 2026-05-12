package k.itindr.features.auth.register

import androidx.test.core.app.ActivityScenario
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import k.itindr.AuthActivity
import k.itindr.features.auth.start.StartScreen
import org.junit.Test

class RegisterScreenTest : TestCase() {

    @Test
    fun navigateBackToStartByButton() =
        run("User press on the back button at the BOTTOM OF THE SCREEN and application navigate from RegisterScreen to StartScreen") {

            ActivityScenario.launch(AuthActivity::class.java)

            step("1. Open the register screen") {
                StartScreen.registerButton.click()
            }
            step("2. Press back button") {
                RegisterScreen.backButton.click()
            }
            step("3. StartScreen is visible") {
                StartScreen.loginButton.isDisplayed()
            }
        }

    @Test
    fun navigateBackToStartBySystemButton() =
        run("User press on the SYSTEM back button and application navigate from RegisterScreen to StartScreen") {

            ActivityScenario.launch(AuthActivity::class.java)

            step("1. Open the register screen") {
                StartScreen.registerButton.click()
            }
            step("2. Press the back button") {
                device.uiDevice.pressBack()
            }
            step("3. The StartScreen is visible") {
                StartScreen.loginButton.isDisplayed()
            }
        }
}
