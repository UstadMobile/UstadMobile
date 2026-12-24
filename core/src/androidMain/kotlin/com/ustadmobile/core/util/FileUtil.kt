package com.ustadmobile.core.util

import androidx.core.net.toUri
import com.ustadmobile.core.io.ext.makeTempDir

actual fun createTemporaryDir(prefix: String): String {
    return makeTempDir(prefix).toUri().toString()
}