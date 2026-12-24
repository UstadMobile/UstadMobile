package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.PersonParentJoin

fun PersonParentJoin.shallowCopy(block: PersonParentJoin.() -> Unit): PersonParentJoin = copy().apply(block)