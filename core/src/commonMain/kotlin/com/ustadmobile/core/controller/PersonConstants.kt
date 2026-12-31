package com.ustadmobile.core.controller

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.lib.db.entities.Person
import kotlin.jvm.JvmStatic

object PersonConstants  {

    @JvmStatic
    val GENDER_MESSAGE_ID_MAP = mapOf(
        Person.GENDER_FEMALE to Res.string.female,
        Person.GENDER_MALE to Res.string.male,
        Person.GENDER_OTHER to Res.string.other,
        Person.GENDER_UNSET to Res.string.unset,
    )

}