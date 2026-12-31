package com.ustadmobile.core.util.ext

import com.ustadmobile.core.generated.resources.Res
import com.ustadmobile.core.generated.resources.dropped_out
import com.ustadmobile.core.generated.resources.failed
import com.ustadmobile.core.generated.resources.graduated
import com.ustadmobile.core.generated.resources.in_progress
import com.ustadmobile.core.generated.resources.parent
import com.ustadmobile.core.generated.resources.pending
import com.ustadmobile.core.generated.resources.student
import com.ustadmobile.core.generated.resources.teacher
import com.ustadmobile.core.generated.resources.unset
import com.ustadmobile.core.impl.UstadMobileSystemImpl
import com.ustadmobile.lib.db.entities.ClazzEnrolment
import com.ustadmobile.lib.db.entities.ClazzEnrolment.Companion.ROLE_STUDENT_PENDING
import com.ustadmobile.lib.db.entities.ClazzEnrolmentWithLeavingReason

val ROLE_TO_MESSAGEID_MAP = mapOf(
        ClazzEnrolment.ROLE_STUDENT to Res.string.student,
        ClazzEnrolment.ROLE_STUDENT_PENDING to Res.string.student,
        ClazzEnrolment.ROLE_TEACHER to Res.string.teacher,
        ClazzEnrolment.ROLE_PARENT to Res.string.parent
)

fun ClazzEnrolment.roleToString(context: Any, systemImpl: UstadMobileSystemImpl): String {
    val roleMessageId = ROLE_TO_MESSAGEID_MAP[clazzEnrolmentRole] ?: Res.string.unset

    var roleStr = systemImpl.getString(roleMessageId)
    if(clazzEnrolmentRole == ClazzEnrolment.ROLE_STUDENT_PENDING) {
        roleStr += "(${systemImpl.getString(Res.string.pending)})"
    }

    return roleStr
}

val OUTCOME_TO_MESSAGE_ID_MAP = mapOf(
        ClazzEnrolment.OUTCOME_IN_PROGRESS to Res.string.in_progress,
        ClazzEnrolment.OUTCOME_DROPPED_OUT to Res.string.dropped_out,
        ClazzEnrolment.OUTCOME_FAILED to Res.string.failed,
        ClazzEnrolment.OUTCOME_GRADUATED to Res.string.graduated)

fun ClazzEnrolment.outcomeToString(context: Any, systemImpl: UstadMobileSystemImpl): String {
    val outcomeMessageId = OUTCOME_TO_MESSAGE_ID_MAP[clazzEnrolmentOutcome] ?: Res.string.unset

    var outcomeStr = systemImpl.getString(outcomeMessageId)
    if(this is ClazzEnrolmentWithLeavingReason) {
        if (clazzEnrolmentLeavingReasonUid != 0L) {
            outcomeStr += " (${leavingReason?.leavingReasonTitle})"
        }
    }

    return outcomeStr
}

fun ClazzEnrolment.isRolePending() = (clazzEnrolmentRole == ROLE_STUDENT_PENDING)