package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.CourseGroupMember

fun CourseGroupMember.shallowCopy(block: CourseGroupMember.() -> Unit): CourseGroupMember = copy().apply(block)