package com.ustadmobile.core.viewmodel.contententry

import com.ustadmobile.lib.db.entities.ContentEntry
import org.jetbrains.compose.resources.StringResource
import com.ustadmobile.core.generated.resources.*

val ContentEntry.contentTypeStringResource: StringResource
    get() {
        return if(!leaf) {
            Res.string.folder
        }else {
            when(contentTypeFlag) {
                ContentEntry.TYPE_COLLECTION -> Res.string.collection
                ContentEntry.TYPE_EBOOK -> Res.string.ebook
                ContentEntry.TYPE_INTERACTIVE_EXERCISE -> Res.string.interactive
                ContentEntry.TYPE_VIDEO -> Res.string.video
                ContentEntry.TYPE_AUDIO -> Res.string.audio
                ContentEntry.TYPE_DOCUMENT -> Res.string.document
                ContentEntry.TYPE_ARTICLE -> Res.string.article
                else -> Res.string.blank
            }
        }
    }
