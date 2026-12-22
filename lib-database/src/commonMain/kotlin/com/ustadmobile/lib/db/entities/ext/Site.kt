package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.Site

fun Site.shallowCopy(block: Site.() -> Unit): Site =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")