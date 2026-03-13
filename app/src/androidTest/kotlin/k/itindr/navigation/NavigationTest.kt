package k.itindr.navigation

import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import k.itindr.AuthActivity
import k.itindr.features.about.AboutScreen
import k.itindr.features.auth.register.RegisterScreen
import k.itindr.features.auth.start.StartScreen
import org.junit.Rule
import org.junit.Test

class NavigationTest : TestCase() {

    @get:Rule
    val authActivityRule = ActivityScenarioRule(AuthActivity::class.java)

    @Test
    fun testNavigationToMainActivity() = run {
        step("1. Navigate from start to register") {
            StartScreen.registerButton.click()
        }

        step("2. Navigate from register to about") {
            RegisterScreen {
                registerButton {
                    isDisplayed()
                    click()
                }
            }
        }

        step("3. Navigate from about to MainActivity") {
            AboutScreen {
                saveButton {
                    isDisplayed()
                    click()
                }
            }
        }

        step("4. Verify MainActivity is displayed") {
            MainActivityScreen {
                titleText {
                    isDisplayed()
                }
            }
        }
    }
}
