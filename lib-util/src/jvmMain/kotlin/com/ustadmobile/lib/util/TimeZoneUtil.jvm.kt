package com.ustadmobile.lib.util

import java.util.TimeZone

actual fun getDefaultTimeZoneId(): String {
    return TimeZone.getDefault().id
}