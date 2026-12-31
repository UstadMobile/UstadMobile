package com.ustadmobile.door.flow

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

fun <T> Any.doorFlow(
    tables: Array<String>,
    block: suspend () -> T
): Flow<T> = flow {
    emit(block())
}
