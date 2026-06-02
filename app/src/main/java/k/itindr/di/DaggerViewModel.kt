package k.itindr.di

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * Создает viewModel внутри Compose функции
 */
@Composable
inline fun <reified T : ViewModel> daggerViewModel(): T {
    val factory = LocalViewModelFactory.current
    return viewModel(
        key = T::class.java.name,
        factory = factory,
    )
}
