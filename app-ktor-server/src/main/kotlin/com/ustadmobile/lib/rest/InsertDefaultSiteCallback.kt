package com.ustadmobile.lib.rest

import com.ustadmobile.core.db.DummyDoorDatabaseCallbackSync
import com.ustadmobile.core.db.DummyDoorDbType
import com.ustadmobile.core.db.DummyDoorSqlDatabase
import com.ustadmobile.core.db.dbType
import com.ustadmobile.lib.util.getSystemTimeInMillis
import com.ustadmobile.lib.util.randomString

class InsertDefaultSiteCallback: DummyDoorDatabaseCallbackSync {
    override fun onCreate(db: DummyDoorSqlDatabase) {
        val falseStr = if(db.dbType() == DummyDoorDbType.SQLITE) "0" else "false"
        val createSiteSql = """INSERT INTO Site(siteUid, sitePcsn, siteLcsn, siteLcb, siteLct, siteName, guestLogin, registrationAllowed, authSalt) 
                      VALUES(1, 0, 0, 0, ${getSystemTimeInMillis()}, 'My site', $falseStr, $falseStr, '${randomString(20)}')
            """.trimMargin()
        db.execSQL(createSiteSql)
    }

    override fun onOpen(db: DummyDoorSqlDatabase) {
        //Do nothing
    }
}