package com.ustadmobile.core.viewmodel.courseblock

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.lib.db.entities.ClazzAssignment
import com.ustadmobile.lib.db.entities.ContentEntry
import org.jetbrains.compose.resources.StringResource

class CourseBlockViewModelConstants {

    @kotlinx.serialization.Serializable
    enum class CompletionCriteria(val stringResource: StringResource, val value: Int) {
        AUTOMATIC(Res.string.automatic, ContentEntry.COMPLETION_CRITERIA_AUTOMATIC),
        MIN_SCORE(Res.string.minimum_score, ContentEntry.COMPLETION_CRITERIA_MIN_SCORE),
        STUDENT_SELF_MARKS(Res.string.student_marks_content, ContentEntry.COMPLETION_CRITERIA_MARKED_BY_STUDENT),
        ASSIGNMENT_SUBMITTED(Res.string.submitted_key, ClazzAssignment.COMPLETION_CRITERIA_SUBMIT),
        ASSIGNMENT_GRADED(Res.string.graded, ClazzAssignment.COMPLETION_CRITERIA_GRADED);

        companion object {

            fun valueOf(value: Int) : CompletionCriteria {
                return values().firstOrNull { it.value == value } ?: values().first()
            }

        }

    }

}