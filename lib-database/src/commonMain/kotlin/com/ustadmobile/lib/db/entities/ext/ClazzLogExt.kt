package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.ClazzLog

fun ClazzLog.shallowCopy(block: ClazzLog.() -> Unit): ClazzLog =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")
