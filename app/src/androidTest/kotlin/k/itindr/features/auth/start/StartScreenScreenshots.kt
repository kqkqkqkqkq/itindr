package k.itindr.features.auth.start

import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.kaspersky.kaspresso.testcases.api.testcase.DocLocScreenshotTestCase
import k.itindr.AuthActivity
import org.junit.Rule
import org.junit.Test

class StartScreenScreenshots : DocLocScreenshotTestCase(locales = "en, ru") {

    @Test
    fun takeLocalesScreenshots() =
        run("Verify Russian and English locales") {

            ActivityScenario.launch(AuthActivity::class.java)

            step("Take initial state screenshoots") {
                StartScreen {
                    captureScreenshot("Initial state")
                }
            }
        }
}
