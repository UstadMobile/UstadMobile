package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.CourseAssignmentSubmission

fun CourseAssignmentSubmission.shallowCopy(block: CourseAssignmentSubmission.() -> Unit): CourseAssignmentSubmission = copy().apply(block)
