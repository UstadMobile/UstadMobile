package com.ustadmobile.core.viewmodel.systempermission

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.db.PermissionFlags

object SystemPermissionConstants {

    val SYSTEM_PERMISSION_LABELS = listOf(
        Res.string.add_new_users to PermissionFlags.ADD_PERSON,
        Res.string.view_all_users to PermissionFlags.PERSON_VIEW,
        Res.string.edit_all_users to PermissionFlags.EDIT_ALL_PERSONS,
        Res.string.reset_passwords to PermissionFlags.RESET_PASSWORDS,
        Res.string.manage_user_permissions to PermissionFlags.MANAGE_USER_PERMISSIONS,
        Res.string.add_new_courses to PermissionFlags.ADD_COURSE,
        Res.string.view_all_courses to PermissionFlags.COURSE_VIEW,
        Res.string.edit_all_courses to PermissionFlags.COURSE_EDIT,
        Res.string.moderate_all_courses to PermissionFlags.COURSE_MODERATE,
        Res.string.direct_enrol_users_onto_courses to PermissionFlags.DIRECT_ENROL,
        Res.string.manage_student_enrolments_for_all_courses to PermissionFlags.COURSE_MANAGE_STUDENT_ENROLMENT,
        Res.string.manage_teacher_enrolments_for_all_courses to PermissionFlags.COURSE_MANAGE_TEACHER_ENROLMENT,
        Res.string.view_attendance_records_for_all_courses to PermissionFlags.COURSE_ATTENDANCE_VIEW,
        Res.string.edit_attendance_records_for_all_courses to PermissionFlags.COURSE_ATTENDANCE_RECORD,
        Res.string.view_learning_records_for_all_courses to PermissionFlags.COURSE_LEARNINGRECORD_VIEW,
        Res.string.edit_learning_records_for_all_courses to PermissionFlags.COURSE_LEARNINGRECORD_EDIT,
    )

}