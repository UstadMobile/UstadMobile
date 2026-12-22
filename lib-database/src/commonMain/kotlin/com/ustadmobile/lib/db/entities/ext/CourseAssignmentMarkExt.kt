package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.CourseAssignmentMark

fun CourseAssignmentMark.shallowCopy(block: CourseAssignmentMark.() -> Unit): CourseAssignmentMark =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")
