package com.ustadmobile.core.impl.locale.entityconstants

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.util.MessageIdOption2
import com.ustadmobile.lib.db.entities.Schedule
import com.ustadmobile.lib.db.entities.Schedule.Companion.SCHEDULE_FREQUENCY_DAILY
import com.ustadmobile.lib.db.entities.Schedule.Companion.SCHEDULE_FREQUENCY_WEEKLY

object ScheduleConstants {

    val DAY_MESSAGE_IDS = listOf(
        MessageIdOption2(Res.string.sunday, Schedule.DAY_SUNDAY),
        MessageIdOption2(Res.string.monday, Schedule.DAY_MONDAY),
        MessageIdOption2(Res.string.tuesday, Schedule.DAY_TUESDAY),
        MessageIdOption2(Res.string.wednesday, Schedule.DAY_WEDNESDAY),
        MessageIdOption2(Res.string.thursday, Schedule.DAY_THURSDAY),
        MessageIdOption2(Res.string.friday, Schedule.DAY_FRIDAY),
        MessageIdOption2(Res.string.saturday, Schedule.DAY_SATURDAY)
    )

    val DAY_MESSAGE_ID_MAP = DAY_MESSAGE_IDS.map {
        it.value to it.stringResource
    }.toMap()

    val SCHEDULE_FREQUENCY_MESSAGE_ID_MAP = mapOf(
        SCHEDULE_FREQUENCY_DAILY to Res.string.daily,
        SCHEDULE_FREQUENCY_WEEKLY to Res.string.weekly,
    )


}