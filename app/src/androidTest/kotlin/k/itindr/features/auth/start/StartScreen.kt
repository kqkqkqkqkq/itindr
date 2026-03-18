package k.itindr.features.auth.start

import com.kaspersky.kaspresso.screens.KScreen
import io.github.kakaocup.kakao.image.KImageView
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import k.itindr.R

object StartScreen : KScreen<StartScreen>() {

    override val layoutId: Int = R.layout.fragment_start
    override val viewClass: Class<*> = StartFragment::class.java

    val backgroundImage = KImageView { withId(R.id.background_image) }
    val textLogoImage = KImageView { withId(R.id.text_logo_image) }
    val startText = KTextView { withId(R.id.start_text) }
    val registerButton = KButton { withContentDescription(R.string.register_button_start_content_description) }
    val loginButton = KButton { withId(R.id.login_button) }
}
