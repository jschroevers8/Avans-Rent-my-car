package rmc.frontend

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import rmc.frontend.plugins.koin.appModule

class RmcApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@RmcApp)
            modules(appModule)
        }
    }
}