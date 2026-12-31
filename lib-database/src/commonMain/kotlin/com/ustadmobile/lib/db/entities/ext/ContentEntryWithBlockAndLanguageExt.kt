package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.ContentEntryWithBlockAndLanguage

fun ContentEntryWithBlockAndLanguage.shallowCopy(block: ContentEntryWithBlockAndLanguage.() -> Unit): ContentEntryWithBlockAndLanguage =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")