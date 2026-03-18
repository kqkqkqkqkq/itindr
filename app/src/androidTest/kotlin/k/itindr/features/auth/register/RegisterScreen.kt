package k.itindr.features.auth.register

import androidx.test.espresso.matcher.ViewMatchers
import androidx.test.espresso.matcher.ViewMatchers.hasSibling
import com.kaspersky.kaspresso.screens.KScreen
import io.github.kakaocup.kakao.common.utilities.getResourceString
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import k.itindr.R

object RegisterScreen : KScreen<RegisterScreen>() {
    override val layoutId: Int = R.layout.fragment_register
    override val viewClass: Class<*> = RegisterFragment::class.java

    val registerButton = KButton {
        withContentDescription(R.string.register_button_register_content_description)
    }

    val backButton = KButton {
        withContentDescription(R.string.back_button_register_content_description)
    }
}
