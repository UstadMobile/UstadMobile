package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.ContentEntry

fun ContentEntry.shallowCopy(block: ContentEntry.() -> Unit): ContentEntry =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")
