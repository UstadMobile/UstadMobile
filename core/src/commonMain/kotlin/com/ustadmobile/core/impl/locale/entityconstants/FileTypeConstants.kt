package com.ustadmobile.core.impl.locale.entityconstants

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.util.MessageIdOption2
import com.ustadmobile.lib.db.entities.ClazzAssignment

object FileTypeConstants {

    val FILE_TYPE_MESSAGE_IDS = listOf(
        MessageIdOption2(Res.string.file_type_any, ClazzAssignment.FILE_TYPE_ANY),
        MessageIdOption2(Res.string.file_document, ClazzAssignment.FILE_TYPE_DOC),
        MessageIdOption2(Res.string.file_image, ClazzAssignment.FILE_TYPE_IMAGE),
        MessageIdOption2(Res.string.video, ClazzAssignment.FILE_TYPE_VIDEO),
        MessageIdOption2(Res.string.audio, ClazzAssignment.FILE_TYPE_AUDIO),
    )
}