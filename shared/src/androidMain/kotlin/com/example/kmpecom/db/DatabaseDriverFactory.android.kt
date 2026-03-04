package com.example.kmpecom.db

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import example.kmpecom.db.KmpEcomDatabase

actual class DatabaseDriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(
            schema = KmpEcomDatabase.Schema,
            context = context,
            name = "KmpEcom.Database.db"
        )
    }
}