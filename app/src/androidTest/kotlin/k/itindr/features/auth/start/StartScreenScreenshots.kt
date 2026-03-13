package k.itindr.features.auth.start

import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.kaspersky.kaspresso.testcases.api.testcase.DocLocScreenshotTestCase
import k.itindr.AuthActivity
import org.junit.Rule
import org.junit.Test

class StartScreenScreenshots : DocLocScreenshotTestCase(locales = "en, ru") {

    @get:Rule
    val activityRule = ActivityScenarioRule(AuthActivity::class.java)

    @Test
    fun takeLocalesScreenshots() {
        run {
            step("Take initial state screenshoots") {
                StartScreen {
                    captureScreenshot("Initial state")
                }
            }
        }
    }
}
