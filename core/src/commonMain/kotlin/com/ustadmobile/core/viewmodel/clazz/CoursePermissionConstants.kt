package com.ustadmobile.core.viewmodel.clazz

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.db.PermissionFlags

object CoursePermissionConstants {

    val COURSE_PERMISSIONS_LABELS = listOf(
        Res.string.view_course to PermissionFlags.COURSE_VIEW,
        Res.string.view_members to PermissionFlags.PERSON_VIEW,
        Res.string.edit_course to PermissionFlags.COURSE_EDIT,
        Res.string.moderate to PermissionFlags.COURSE_MODERATE,
        Res.string.manage_student_enrolments to PermissionFlags.COURSE_MANAGE_STUDENT_ENROLMENT,
        Res.string.manage_teacher_enrolments to PermissionFlags.COURSE_MANAGE_TEACHER_ENROLMENT,
        Res.string.permission_attendance_select to PermissionFlags.COURSE_ATTENDANCE_VIEW,
        Res.string.permission_attendance_update to PermissionFlags.COURSE_ATTENDANCE_RECORD,
        Res.string.view_learning_records to PermissionFlags.COURSE_LEARNINGRECORD_VIEW,
        Res.string.edit_learning_records to PermissionFlags.COURSE_LEARNINGRECORD_EDIT,
    )

}