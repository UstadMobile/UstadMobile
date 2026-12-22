package com.ustadmobile.lib.db.entities.ext

import com.ustadmobile.lib.db.entities.ReportFilter

fun ReportFilter.shallowCopy(block: ReportFilter.() -> Unit): ReportFilter =
    throw UnsupportedOperationException("Shallow-copy generation is unavailable during the Room migration")