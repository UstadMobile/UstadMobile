package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.LeavingReason

fun LeavingReason.shallowCopy(block: LeavingReason.() -> Unit): LeavingReason =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")