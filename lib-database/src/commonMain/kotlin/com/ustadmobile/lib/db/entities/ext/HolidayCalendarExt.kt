package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.HolidayCalendar

fun HolidayCalendar.shallowCopy(block: HolidayCalendar.() -> Unit): HolidayCalendar =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")
