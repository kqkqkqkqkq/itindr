package k.itindr

import android.app.Application

class App: Application() {
    override fun onCreate() {
        instance = this
        super.onCreate()
    }

    companion object {
        lateinit var instance: App
            private set
    }
}
