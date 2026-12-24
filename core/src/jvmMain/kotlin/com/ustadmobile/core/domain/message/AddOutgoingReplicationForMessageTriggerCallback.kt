package com.ustadmobile.core.domain.message

import com.ustadmobile.core.db.DummyDoorDatabaseCallbackSync
import com.ustadmobile.core.db.DummyDoorSqlDatabase
import com.ustadmobile.core.db.dbType

class AddOutgoingReplicationForMessageTriggerCallback : DummyDoorDatabaseCallbackSync{

    override fun onCreate(db: DummyDoorSqlDatabase) {
        GenerateOutgoingReplicationForMessageTriggerUseCase().invoke(db.dbType()).forEach { sql ->
            db.execSQL(sql)
        }
    }

    override fun onOpen(db: DummyDoorSqlDatabase) {

    }
}