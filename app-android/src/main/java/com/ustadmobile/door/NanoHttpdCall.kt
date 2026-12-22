package com.ustadmobile.door

/**
 * Minimal context type retained for the Android DI context translator.
 */
data class NanoHttpdCall(
    val urlParams: Map<String, String> = emptyMap(),
)
