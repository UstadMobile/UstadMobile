package com.ustadmobile.core.impl.locale.entityconstants

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.util.MessageIdOption2
import com.ustadmobile.lib.db.entities.ContentEntry

object ContentEntryTypeLabelConstants {

    val TYPE_LABEL_MESSAGE_IDS = listOf(
        MessageIdOption2(Res.string.ebook, ContentEntry.TYPE_EBOOK),
        MessageIdOption2(Res.string.video, ContentEntry.TYPE_VIDEO),
        MessageIdOption2(Res.string.document, ContentEntry.TYPE_DOCUMENT),
        MessageIdOption2(Res.string.article, ContentEntry.TYPE_ARTICLE),
        MessageIdOption2(Res.string.collection, ContentEntry.TYPE_COLLECTION),
        MessageIdOption2(Res.string.interactive, ContentEntry.TYPE_INTERACTIVE_EXERCISE),
        MessageIdOption2(Res.string.audio, ContentEntry.TYPE_AUDIO)
    )
}