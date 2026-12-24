package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.CourseTerminology

fun CourseTerminology.shallowCopy(block: CourseTerminology.() -> Unit): CourseTerminology =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")
