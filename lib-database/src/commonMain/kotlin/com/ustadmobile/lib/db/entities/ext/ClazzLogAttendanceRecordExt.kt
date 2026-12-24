package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.ClazzLogAttendanceRecord

fun ClazzLogAttendanceRecord.shallowCopy(block: ClazzLogAttendanceRecord.() -> Unit): ClazzLogAttendanceRecord =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")