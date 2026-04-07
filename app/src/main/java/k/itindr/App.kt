package k.itindr

import android.app.Application
import k.itindr.di.AppComponent
import k.itindr.di.DaggerAppComponent

class App: Application() {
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
