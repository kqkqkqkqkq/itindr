package k.itindr.navigation

import androidx.test.core.app.ActivityScenario
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import k.itindr.AuthActivity
import k.itindr.features.about.AboutScreen
import k.itindr.features.auth.register.RegisterScreen
import k.itindr.features.auth.start.StartScreen
import org.junit.Test

class NavigationTest : TestCase() {

    @Test
    fun testNavigationToMainActivity() =
        run("Navigation from AuthActivity to MainActivity and check authorization flow") {

            ActivityScenario.launch(AuthActivity::class.java)

            step("1. Navigate from start to register") {
                StartScreen.registerButton.click()
            }

            step("2. Navigate from register to about") {
                RegisterScreen.registerButton.click()
            }

            step("3. Navigate from about to MainActivity") {
                AboutScreen.saveButton.click()
            }

            step("4. Verify MainActivity is displayed") {
                MainActivityScreen.titleText.isDisplayed()
            }
        }
}
