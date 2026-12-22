package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.PersonAndDisplayDetail

fun PersonAndDisplayDetail.shallowCopy(block: PersonAndDisplayDetail.() -> Unit): PersonAndDisplayDetail = copy().apply(block)
