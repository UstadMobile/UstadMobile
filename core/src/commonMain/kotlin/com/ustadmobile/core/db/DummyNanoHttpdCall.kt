package com.ustadmobile.core.db

/**
 * Minimal context type retained for DI context translator across platforms.
 */
data class DummyNanoHttpdCall(
    val urlParams: Map<String, String> = emptyMap(),
)
