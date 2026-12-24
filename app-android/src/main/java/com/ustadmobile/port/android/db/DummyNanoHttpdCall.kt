package com.ustadmobile.port.android.db

/**
 * Minimal context type retained for the Android DI context translator.
 */
data class DummyNanoHttpdCall(
    val urlParams: Map<String, String> = emptyMap(),
)