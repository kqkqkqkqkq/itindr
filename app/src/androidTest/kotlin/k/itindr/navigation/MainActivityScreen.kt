package k.itindr.navigation

import androidx.test.espresso.matcher.ViewMatchers.withText
import com.kaspersky.kaspresso.screens.KScreen
import io.github.kakaocup.kakao.text.KTextView
import k.itindr.MainActivity
import k.itindr.R

object MainActivityScreen : KScreen<MainActivityScreen>() {
    override val layoutId: Int = R.layout.activity_main
    override val viewClass: Class<*> = MainActivity::class.java

    val titleText = KTextView { withText("Main Activity") }
}
