package com.example.kmpecom.core.di

import app.cash.sqldelight.db.SqlDriver
import com.example.kmpecom.article.ArticleViewModel
import com.example.kmpecom.db.DatabaseDriverFactory
import example.kmpecom.db.KmpEcomDatabase
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import kotlin.math.sin


val androidModule = module {
   viewModel { ArticleViewModel(get()) }
}

val databaseModule = module {
    single<SqlDriver> { DatabaseDriverFactory(get()).createDriver() }
    single<KmpEcomDatabase> { KmpEcomDatabase(get()) }
}