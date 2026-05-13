package k.itindr.navigation

import androidx.test.espresso.matcher.ViewMatchers.withText
import com.kaspersky.kaspresso.screens.KScreen
import io.github.kakaocup.kakao.text.KTextView
import k.itindr.MainActivity
import k.itindr.R

object MainActivityScreen : KScreen<MainActivityScreen>() {
    override val layoutId: Int = R.layout.activity_main
    override val viewClass: Class<*> = MainActivity::class.java

    /**
     * **Почему проверка по тексту?**
     *
     * > Нужно, чтобы тест был корректным для конкретной версии приложения.
     * > Когда я поменяю верстку на MainActivity тесты упадут.
     * > Это в будущем поможет переписать этот тест уже для измененного лэйаута
     *
     * Так то конечно нужно выносить все строки в ресурсы :)
    */
    val titleText = KTextView { withText("Main Activity") }
}
