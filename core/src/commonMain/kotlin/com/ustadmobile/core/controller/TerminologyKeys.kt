package com.ustadmobile.core.controller

import com.ustadmobile.core.generated.resources.*
import kotlin.jvm.JvmStatic

object TerminologyKeys {

    const val TEACHER_KEY = "Teacher"
    const val STUDENT_KEY = "Student"
    const val TEACHERS_KEY = "Teachers"
    const val STUDENTS_KEY = "Students"
    const val ADD_TEACHER_KEY = "AddTeacher"
    const val ADD_STUDENT_KEY = "AddStudent"


    @JvmStatic
    val TERMINOLOGY_ENTRY_MESSAGE_ID = mapOf(
        TEACHER_KEY to Res.string.teacher,
        STUDENT_KEY to Res.string.student,
        TEACHERS_KEY to Res.string.teachers_literal,
        STUDENTS_KEY to Res.string.students,
        ADD_TEACHER_KEY to Res.string.add_a_teacher,
        ADD_STUDENT_KEY to Res.string.add_a_student
    )


}