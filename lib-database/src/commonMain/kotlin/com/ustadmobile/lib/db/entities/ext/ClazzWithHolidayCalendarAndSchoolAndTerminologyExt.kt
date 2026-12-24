package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.ClazzWithHolidayCalendarAndAndTerminology


fun ClazzWithHolidayCalendarAndAndTerminology.shallowCopy(block: ClazzWithHolidayCalendarAndAndTerminology.() -> Unit): ClazzWithHolidayCalendarAndAndTerminology =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")