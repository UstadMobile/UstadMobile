package com.ustadmobile.core.viewmodel.clazzassignment

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.lib.db.entities.ClazzAssignment
import com.ustadmobile.lib.db.entities.CourseAssignmentSubmission
import org.jetbrains.compose.resources.StringResource

object ClazzAssignmentViewModelConstants {

    val SUBMISSION_STAUTUS_MESSAGE_ID = mapOf(
        CourseAssignmentSubmission.SUBMITTED to Res.string.submitted_key,
        CourseAssignmentSubmission.MARKED to Res.string.marked_key,
        CourseAssignmentSubmission.NOT_SUBMITTED to Res.string.not_submitted,
    )

    enum class TextLimitType(val stringResource: StringResource, val value: Int) {
        LIMIT_WORDS(Res.string.words, ClazzAssignment.TEXT_WORD_LIMIT),
        LIMIT_CHARS(Res.string.characters, ClazzAssignment.TEXT_CHAR_LIMIT),
    }

    enum class MarkingType(val value: Int) {
        TEACHER(ClazzAssignment.MARKED_BY_COURSE_LEADER),
        PEERS(ClazzAssignment.MARKED_BY_PEERS);

        companion object {

            fun valueOf(value: Int): MarkingType {
                return values().firstOrNull { it.value == value } ?: values().first()
            }
        }
    }

}