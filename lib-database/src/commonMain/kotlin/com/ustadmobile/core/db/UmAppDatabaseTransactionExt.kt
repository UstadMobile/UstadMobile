package com.ustadmobile.core.db

/**
 * Temporary compatibility shim. The block runs against this database without a transaction.
 */
suspend fun <T : UmAppDatabase, R> T.withDoorTransactionAsync(
    block: suspend (T) -> R
): R = block(this)
