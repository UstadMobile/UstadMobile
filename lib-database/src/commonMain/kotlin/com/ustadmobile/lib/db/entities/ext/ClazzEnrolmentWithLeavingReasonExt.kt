package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.ClazzEnrolmentWithLeavingReason

fun ClazzEnrolmentWithLeavingReason.shallowCopy(block: ClazzEnrolmentWithLeavingReason.() -> Unit): ClazzEnrolmentWithLeavingReason =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")