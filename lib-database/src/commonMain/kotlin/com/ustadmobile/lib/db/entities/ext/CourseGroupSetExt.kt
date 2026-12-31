package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.CourseGroupSet

fun CourseGroupSet.shallowCopy(block: CourseGroupSet.() -> Unit): CourseGroupSet =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")