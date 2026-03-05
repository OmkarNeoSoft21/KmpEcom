package com.example.kmpecom.di

import app.cash.sqldelight.db.SqlDriver
import com.example.kmpecom.db.DatabaseDriverFactory
import example.kmpecom.db.KmpEcomDatabase
import org.koin.dsl.module


val databaseModule = module {
    single<SqlDriver> { DatabaseDriverFactory().createDriver() }
    single<KmpEcomDatabase> { KmpEcomDatabase(get()) }
}