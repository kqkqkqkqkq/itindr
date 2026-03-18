package k.itindr.features.auth.start

import androidx.test.core.app.ActivityScenario
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import k.itindr.AuthActivity
import k.itindr.R
import org.junit.Ignore
import org.junit.Test


class StartScreenTest : TestCase() {

    @Test
    fun testTopSection() =
        run("Verify the top section is displayed") {

            ActivityScenario.launch(AuthActivity::class.java)

            step("1. Checking the logo is visible") {
                StartScreen {
                    textLogoImage {
                        isCompletelyDisplayed()
                        hasDrawable(R.drawable.ic_text_logo)
                    }
                }
            }
            step("2. Checking the start text is visible") {
                StartScreen {
                    startText {
                        isCompletelyDisplayed()
                        hasText(R.string.start_text)
                    }
                }
            }
        }

    @Test
    fun testBottomSection() =
        run("Verify the bottom section is displayed") {

            ActivityScenario.launch(AuthActivity::class.java)

            step("1. Checking the register button is visible and clickable") {
                StartScreen {
                    registerButton {
                        isClickable()
                        isCompletelyDisplayed()
                        hasText(R.string.register)
                    }
                }
            }

            step("2. Checking the login button is visible and clickable") {
                StartScreen {
                    loginButton {
                        isClickable()
                        isCompletelyDisplayed()
                        hasText(R.string.login)
                    }
                }
            }
        }

    @Test
    fun testBackgroundImage() =
        run("Verify the background image is displayed") {

            ActivityScenario.launch(AuthActivity::class.java)

            step("1. Checking the background image is visible") {
                StartScreen {
                    backgroundImage {
                        isCompletelyDisplayed()
                        hasDrawable(R.drawable.ic_start_background)
                    }
                }
            }
        }

    @Test
    @Ignore("Checking if the tests are working")
    fun testBackgroundImageFail() =
        run("Verify the background image is NOT displayed") {

            ActivityScenario.launch(AuthActivity::class.java)

            step("1. Checking the background is NOT visible") {
                StartScreen {
                    backgroundImage {
                        isInvisible()
                    }
                }
            }
        }
}
