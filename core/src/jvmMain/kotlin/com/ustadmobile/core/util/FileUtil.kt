package com.ustadmobile.core.util

import java.nio.file.Files

actual fun createTemporaryDir(prefix: String): String {
    return Files.createTempDirectory(prefix).toUri().toString()
}
