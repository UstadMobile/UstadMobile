package com.ustadmobile.core.util


actual fun createTemporaryDir(prefix: String): String {
    return StorageUtil.createTempDir(prefix)
}