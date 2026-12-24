package com.ustadmobile.core.db

abstract class DummyDoorMigration(
    val startVersion: Int,
    val endVersion: Int,
)

class DummyDoorMigrationStatementList(
    startVersion: Int,
    endVersion: Int,
    val migrateStmts: (DummyDoorSqlDatabase) -> List<String>,
) : DummyDoorMigration(startVersion, endVersion)
