package com.ustadmobile.lib.util.ext

import java.sql.ResultSet

fun <T> ResultSet.mapRows(mapper: (ResultSet) -> T): List<T> = buildList {
    while(next()) {
        add(mapper(this@mapRows))
    }
}
