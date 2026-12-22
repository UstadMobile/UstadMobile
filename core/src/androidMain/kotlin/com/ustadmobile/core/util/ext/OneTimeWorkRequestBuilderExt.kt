package com.ustadmobile.core.util.ext

import androidx.work.OneTimeWorkRequest
import com.ustadmobile.lib.util.getSystemTimeInMillis
import java.util.concurrent.TimeUnit

/**
 * Set an initial delay on this WorkRequest if the desired runTime is in the future. Otherwise
 * do nothing (so the workrequest would run immediately)
 */
fun OneTimeWorkRequest.Builder.setInitialDelayIfLater(runTime: Long): OneTimeWorkRequest.Builder {
    val timeUntilRun = runTime - getSystemTimeInMillis()
    if(timeUntilRun > 0)
        setInitialDelay(runTime - getSystemTimeInMillis(), TimeUnit.MILLISECONDS)

    return this
}