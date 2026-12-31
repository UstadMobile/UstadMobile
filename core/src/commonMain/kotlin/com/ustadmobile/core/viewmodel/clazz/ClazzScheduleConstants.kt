package com.ustadmobile.core.viewmodel.clazz

import com.ustadmobile.lib.db.entities.Schedule.Companion.SCHEDULE_FREQUENCY_DAILY
import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.lib.db.entities.Schedule.Companion.DAY_FRIDAY
import com.ustadmobile.lib.db.entities.Schedule.Companion.DAY_MONDAY
import com.ustadmobile.lib.db.entities.Schedule.Companion.DAY_SATURDAY
import com.ustadmobile.lib.db.entities.Schedule.Companion.DAY_SUNDAY
import com.ustadmobile.lib.db.entities.Schedule.Companion.DAY_THURSDAY
import com.ustadmobile.lib.db.entities.Schedule.Companion.DAY_TUESDAY
import com.ustadmobile.lib.db.entities.Schedule.Companion.DAY_WEDNESDAY
import com.ustadmobile.lib.db.entities.Schedule.Companion.SCHEDULE_FREQUENCY_WEEKLY

object ClazzScheduleConstants {

    val SCHEDULE_FREQUENCY_STRING_RESOURCES = mapOf(
        SCHEDULE_FREQUENCY_DAILY to  Res.string.daily,
        SCHEDULE_FREQUENCY_WEEKLY to Res.string.weekly,
    )

    val DAY_STRING_RESOURCES = mapOf(
        DAY_MONDAY to Res.string.monday,
        DAY_TUESDAY to Res.string.tuesday,
        DAY_WEDNESDAY to Res.string.wednesday,
        DAY_THURSDAY to Res.string.thursday,
        DAY_FRIDAY to Res.string.friday,
        DAY_SATURDAY to Res.string.saturday,
        DAY_SUNDAY to Res.string.sunday,
    )



}