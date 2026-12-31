package com.ustadmobile.core.io.ext


actual suspend fun String.isRemote(): Boolean {
    val prefix = substringBefore("//").lowercase()
    return prefix.startsWith("http:") || prefix.startsWith("https:")
}
