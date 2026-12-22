package com.ustadmobile.core.db

data class SqlQuery(
    val sql: String,
    val params: Array<Any>,
)
