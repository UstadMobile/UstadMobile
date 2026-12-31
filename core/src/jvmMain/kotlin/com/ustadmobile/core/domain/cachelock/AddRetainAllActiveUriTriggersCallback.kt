package com.ustadmobile.core.domain.cachelock

import com.ustadmobile.core.db.DummyDoorDatabaseCallbackSync
import com.ustadmobile.core.db.DummyDoorSqlDatabase
import com.ustadmobile.core.db.dbType

class AddRetainAllActiveUriTriggersCallback: DummyDoorDatabaseCallbackSync {

    val useCase = AddRetainAllActiveUriTriggersUseCase()
    override fun onCreate(db: DummyDoorSqlDatabase) {
        useCase(db.dbType()).forEach { sql ->
            db.execSQL(sql)
        }
    }

    override fun onOpen(db: DummyDoorSqlDatabase) {

    }
}