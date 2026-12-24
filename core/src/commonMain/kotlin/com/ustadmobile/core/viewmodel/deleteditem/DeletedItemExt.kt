package com.ustadmobile.core.viewmodel.deleteditem

import com.ustadmobile.lib.db.entities.ContentEntryParentChildJoin
import com.ustadmobile.lib.db.entities.DeletedItem
import org.jetbrains.compose.resources.StringResource
import com.ustadmobile.core.generated.resources.*
val DeletedItem.delItemContentTypeStringResource: StringResource?
    get() = when {
        delItemEntityTable == ContentEntryParentChildJoin.TABLE_ID && delItemIsFolder ->
            Res.string.folder
        delItemEntityTable == ContentEntryParentChildJoin.TABLE_ID -> Res.string.content
        else -> null
    }
