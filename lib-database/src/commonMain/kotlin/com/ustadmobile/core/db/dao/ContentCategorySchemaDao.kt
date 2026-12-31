package com.ustadmobile.core.db.dao

import androidx.room.Query
import com.ustadmobile.lib.db.entities.ContentCategorySchema

abstract class ContentCategorySchemaDao : BaseDao<ContentCategorySchema> {


    @Query("SELECT ContentCategorySchema.* FROM ContentCategorySchema")
    abstract fun publicContentCategorySchemas(): List<ContentCategorySchema>

    @Query("SELECT * FROM ContentCategorySchema WHERE schemaUrl = :schemaUrl")
    abstract fun findBySchemaUrl(schemaUrl: String): ContentCategorySchema?

}
