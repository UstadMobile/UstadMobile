package com.ustadmobile.core.impl.locale.entityconstants

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.util.MessageIdOption2
import com.ustadmobile.lib.db.entities.ClazzEnrolment

object OutcomeConstants {

    val OUTCOME_MESSAGE_IDS = listOf(
        MessageIdOption2(Res.string.in_progress, ClazzEnrolment.OUTCOME_IN_PROGRESS),
        MessageIdOption2(Res.string.graduated, ClazzEnrolment.OUTCOME_GRADUATED),
        MessageIdOption2(Res.string.failed, ClazzEnrolment.OUTCOME_FAILED),
        MessageIdOption2(Res.string.dropped_out, ClazzEnrolment.OUTCOME_DROPPED_OUT),
    )
}