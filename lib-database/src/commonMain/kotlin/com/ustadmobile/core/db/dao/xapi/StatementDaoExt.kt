package com.ustadmobile.core.db.dao.xapi

import com.ustadmobile.core.db.SqlQuery
import com.ustadmobile.lib.db.entities.StatementReportData

suspend fun StatementDao.getResults(sqlStr: String, paramsList: Array<Any>): List<StatementReportData> {
    return getResults(SqlQuery(sqlStr, paramsList))
}