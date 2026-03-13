package k.itindr.features.auth.start

import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import k.itindr.AuthActivity
import k.itindr.R
import org.junit.Ignore
import org.junit.Rule
import org.junit.Test


class StartScreenTest : TestCase() {

    @get:Rule
    val activityRule = ActivityScenarioRule(AuthActivity::class.java)

    @Test
    fun testTopSection() = run {
        step("1. Checking the logo is visible") {
            StartScreen {
                textLogoImage {
                    isVisible()
                    isCompletelyDisplayed()
                    hasDrawable(R.drawable.ic_text_logo)
                }
            }
        }
        step("2. Checking the start text is visible") {
            StartScreen {
                startText {
                    isVisible()
                    isCompletelyDisplayed()
                    hasText(R.string.start_text)
                }
            }
        }
    }

    @Test
    fun testBottomSection() = run {
        step("1. Checking the register button is visible and clickable") {
            StartScreen {
                registerButton {
                    isVisible()
                    isClickable()
                    isCompletelyDisplayed()
                    hasText(R.string.register)
                }
            }
        }

        step("2. Checking the login button is visible and clickable") {
            StartScreen {
                loginButton {
                    isVisible()
                    isClickable()
                    isCompletelyDisplayed()
                    hasText(R.string.login)
                }
            }
        }
    }

    @Test
    fun testBackgroundImage() = run {
        step("1. Checking the background image is visible") {
            StartScreen {
                backgroundImage {
                    isVisible()
                    hasDrawable(R.drawable.ic_start_background)
                }
            }
        }
    }

    @Test
    @Ignore("Checking if the tests are working")
    fun testBackgroundImageFail() = run {
        step("1. Checking the background is not visible") {
            StartScreen {
                backgroundImage {
                    isInvisible()
                }
            }
        }
    }
}
