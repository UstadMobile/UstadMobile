package com.ustadmobile.core.db

interface DummyDoorSqlDatabase {
    val dbTypeInt: Int

    fun execSQL(sql: String)
}

class DummyDoorDbType {
    companion object {
        const val SQLITE = 1
        const val POSTGRES = 2
    }
}

fun DummyDoorSqlDatabase.dbType(): Int = dbTypeInt

interface DummyDoorDatabaseCallbackStatementList {
    fun onCreate(db: DummyDoorSqlDatabase): List<String>

    fun onOpen(db: DummyDoorSqlDatabase): List<String>
}

interface DummyDoorDatabaseCallbackSync {
    fun onCreate(db: DummyDoorSqlDatabase)

    fun onOpen(db: DummyDoorSqlDatabase)
}
