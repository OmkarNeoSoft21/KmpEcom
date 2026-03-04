package com.example.kmpecom.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import example.kmpecom.db.KmpEcomDatabase

actual class DatabaseDriverFactory(){
    actual fun createDriver(): SqlDriver {
        return NativeSqliteDriver(
            schema = KmpEcomDatabase.Schema,
            name = "KmpEcom.Database.db"
        )
    }
}