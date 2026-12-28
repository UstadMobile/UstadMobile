package com.ustadmobile.lib.rest

import com.ustadmobile.core.db.DummyDatabaseBuilder
import com.ustadmobile.core.db.NodeIdAndAuth
import com.ustadmobile.core.db.UmAppDatabase
import org.junit.Assert
import org.junit.Test


class InsertDefaultSiteCallbackTest {

    @Test
    fun givenDatabaseCreated_thenWhenOpened_itShouldBloodyWellBeThereFfs() {
        val dbUrl = "jdbc:sqlite::memory:"
        val nodeIdAndAuth = NodeIdAndAuth(42, "secret")
        val umAppDb = DummyDatabaseBuilder.databaseBuilder(UmAppDatabase::class, dbUrl,
                nodeId = nodeIdAndAuth.nodeId)
            .addSyncCallback(nodeIdAndAuth)
            .addCallback(InsertDefaultSiteCallback())
            .build()

        val defaultSite = umAppDb.siteDao().getSite()
        Assert.assertNotNull(defaultSite)
    }

}