package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.ClazzAssignment

fun ClazzAssignment.shallowCopy(block: ClazzAssignment.() -> Unit): ClazzAssignment = copy().apply(block)