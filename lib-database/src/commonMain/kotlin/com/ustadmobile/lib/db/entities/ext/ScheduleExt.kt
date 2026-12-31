package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.Schedule

fun Schedule.shallowCopy(block: Schedule.() -> Unit): Schedule =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")