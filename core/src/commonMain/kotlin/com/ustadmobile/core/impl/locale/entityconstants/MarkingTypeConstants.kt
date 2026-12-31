package com.ustadmobile.core.impl.locale.entityconstants

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.util.MessageIdOption2
import com.ustadmobile.lib.db.entities.ClazzAssignment

object MarkingTypeConstants {

    val MARKING_TYPE_MESSAGE_IDS = listOf(
        MessageIdOption2(Res.string.teacher, ClazzAssignment.MARKED_BY_COURSE_LEADER),
        MessageIdOption2(Res.string.students, ClazzAssignment.MARKED_BY_PEERS)
    )

}