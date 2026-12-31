package com.ustadmobile.core.db

interface DummyDoorSqlDatabaseJvm : DummyDoorSqlDatabase {
    val connection: java.sql.Connection
}

class DummyDoorMigrationSync(
    startVersion: Int,
    endVersion: Int,
    private val migrate: (java.sql.Connection) -> Unit,
) : DummyDoorMigration(startVersion, endVersion) {

    fun migrate(connection: java.sql.Connection) {
        migrate.invoke(connection)
    }
}
