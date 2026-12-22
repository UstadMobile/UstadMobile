package com.ustadmobile.core.db.dao.xapi

import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ustadmobile.lib.db.entities.xapi.ActivityExtensionEntity

abstract class ActivityExtensionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun upsertListAsync(list: List<ActivityExtensionEntity>)

    @Query("""
        SELECT ActivityExtensionEntity.*
          FROM ActivityExtensionEntity
         WHERE ActivityExtensionEntity.aeeActivityUid = :activityUid 
    """)
    abstract suspend fun findAllByActivityUid(activityUid: Long): List<ActivityExtensionEntity>


}