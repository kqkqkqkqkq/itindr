package k.itindr

import android.app.Application
import android.content.Context
import k.itindr.di.AppComponent
import k.itindr.di.DaggerAppComponent

class App : Application() {
    lateinit var appComponent: AppComponent
        private set

    override fun onCreate() {
        instance = this
        super.onCreate()

        appComponent = DaggerAppComponent.factory().create(this)
    }

    companion object {
        lateinit var instance: App
            private set
    }
}

/**
 * Расширение для получение компонента
 */
val Context.appComponent: AppComponent
    get() = when (this) {
        is App -> this.appComponent
        else -> (this.applicationContext as App).appComponent
    }
