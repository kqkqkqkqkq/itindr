package k.itindr.di

import dagger.Component
import k.itindr.AuthActivity

@Component
interface AppComponent {
    fun inject(authActivity: AuthActivity)
}
