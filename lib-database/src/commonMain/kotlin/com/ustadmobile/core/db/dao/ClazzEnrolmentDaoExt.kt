package com.ustadmobile.core.db.dao

import com.ustadmobile.lib.util.getSystemTimeInMillis

suspend fun ClazzEnrolmentDao.updateDateLeft(clazzEnrolmentUidList: List<Long>, endDate: Long) {
    val updateTime = getSystemTimeInMillis()
    clazzEnrolmentUidList.forEach {
        updateDateLeftByUid(it, endDate, updateTime)
    }
}