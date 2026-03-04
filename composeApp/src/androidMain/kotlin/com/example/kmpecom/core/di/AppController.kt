package com.example.kmpecom.core.di

import android.app.Application
import com.example.kmpecom.di.sharedKoinModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class AppController : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin()
    }

    private fun initKoin() {
        val modules = sharedKoinModule + androidModule + databaseModule
        startKoin {
            androidContext(this@AppController)
            modules(modules)
        }
    }
}