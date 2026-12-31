package com.ustadmobile.core.controller

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.lib.db.entities.ClazzAssignment
import com.ustadmobile.lib.db.entities.CourseAssignmentSubmission
import kotlin.jvm.JvmField

object SubmissionConstants {

    @JvmField
    val FILE_TYPE_MAP = mapOf(
            ClazzAssignment.FILE_TYPE_ANY to Res.string.file_type_any,
            ClazzAssignment.FILE_TYPE_AUDIO to Res.string.audio,
            ClazzAssignment.FILE_TYPE_DOC to Res.string.file_document,
            ClazzAssignment.FILE_TYPE_IMAGE to Res.string.file_image,
            ClazzAssignment.FILE_TYPE_VIDEO to Res.string.video
    )

    @JvmField
    val STATUS_MAP = mapOf(
            CourseAssignmentSubmission.NOT_SUBMITTED to Res.string.not_submitted_cap,
            CourseAssignmentSubmission.SUBMITTED to Res.string.submitted_cap,
            CourseAssignmentSubmission.MARKED to Res.string.marked_cap
    )
}