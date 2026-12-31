package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.Person

fun Person.shallowCopy(block: Person.() -> Unit): Person = copy().apply(block)


