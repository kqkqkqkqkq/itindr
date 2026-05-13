package k.itindr.features.about

import com.kaspersky.kaspresso.screens.KScreen
import io.github.kakaocup.kakao.text.KButton
import k.itindr.R

object AboutScreen : KScreen<AboutScreen>() {
    override val layoutId: Int = R.layout.fragment_about
    override val viewClass: Class<*> = AboutFragment::class.java

    val saveButton = KButton { withId(R.id.save_button) }
}
