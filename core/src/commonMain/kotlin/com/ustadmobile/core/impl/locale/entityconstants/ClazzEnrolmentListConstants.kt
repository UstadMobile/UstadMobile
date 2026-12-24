package com.ustadmobile.core.impl.locale.entityconstants

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.lib.db.entities.ClazzEnrolment
import org.jetbrains.compose.resources.StringResource

object ClazzEnrolmentListConstants {
    val ROLE_TO_STRING_RESOURCE_MAP: Map<Int, StringResource> = mapOf(
        ClazzEnrolment.ROLE_STUDENT to Res.string.student,
        ClazzEnrolment.ROLE_TEACHER to Res.string.teacher,
        ClazzEnrolment.ROLE_PARENT to Res.string.parent,
        ClazzEnrolment.ROLE_STUDENT_PENDING to Res.string.pending
    )

    val OUTCOME_TO_STRING_RESOURCE_MAP: Map<Int, StringResource> = mapOf(
        ClazzEnrolment.OUTCOME_FAILED to Res.string.outcome,
        ClazzEnrolment.OUTCOME_GRADUATED to Res.string.graduated,
        ClazzEnrolment.OUTCOME_DROPPED_OUT to Res.string.dropped_out,
        ClazzEnrolment.OUTCOME_IN_PROGRESS to Res.string.in_progress
    )
}