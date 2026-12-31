package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.Language

fun Language.shallowCopy(block: Language.() -> Unit): Language =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")