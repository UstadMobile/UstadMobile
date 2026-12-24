package com.ustadmobile.core.db.dao

import androidx.room.Insert
import com.ustadmobile.lib.db.entities.*

abstract class ScopedGrantDao {


    @Insert
    abstract suspend fun insertAsync(scopedGrant: ScopedGrant): Long

    @Insert
    abstract suspend fun insertListAsync(scopedGrantList: List<ScopedGrant>)

}