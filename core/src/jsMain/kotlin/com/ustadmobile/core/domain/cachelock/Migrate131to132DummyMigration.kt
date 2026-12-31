package com.ustadmobile.core.domain.cachelock

import com.ustadmobile.core.db.DummyDoorMigrationStatementList
import com.ustadmobile.core.db.DummyDoorSqlDatabase

/**
 * On the server, migrating 131 to 132 means adding triggers to create cache locks for uris to retain
 * On other platforms, it is a dummy migration
 */
val Migrate131to132DummyMigration = DummyDoorMigrationStatementList(131, 132) { _: DummyDoorSqlDatabase ->
    emptyList()
}
