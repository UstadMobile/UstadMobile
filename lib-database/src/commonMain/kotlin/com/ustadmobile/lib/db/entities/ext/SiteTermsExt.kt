package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.SiteTerms

fun SiteTerms.shallowCopy(block: SiteTerms.() -> Unit): SiteTerms =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")
