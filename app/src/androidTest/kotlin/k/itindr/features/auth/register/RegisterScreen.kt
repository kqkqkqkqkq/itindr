package k.itindr.features.auth.register

import androidx.test.espresso.matcher.ViewMatchers
import com.kaspersky.kaspresso.screens.KScreen
import io.github.kakaocup.kakao.common.utilities.getResourceString
import io.github.kakaocup.kakao.edit.KEditText
import io.github.kakaocup.kakao.text.KButton
import io.github.kakaocup.kakao.text.KTextView
import k.itindr.R

object RegisterScreen : KScreen<RegisterScreen>() {
    override val layoutId: Int = R.layout.fragment_register
    override val viewClass: Class<*> = RegisterFragment::class.java

    // TODO("rebind button with description")
    val registerButton = KButton { withId(R.id.register_button) }
    val backButton = KButton { withId(R.id.back_button) }
}
