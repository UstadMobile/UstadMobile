package com.ustadmobile.core.db

import kotlinx.atomicfu.atomic
import kotlin.random.Random

class DummyDoorPrimaryKeyManager {
    private val lastId = atomic(Random.nextLong(1L shl 52, 1L shl 62))

    fun nextId(@Suppress("UNUSED_PARAMETER") tableId: Int): Long = lastId.incrementAndGet()

    suspend fun nextIdAsync(@Suppress("UNUSED_PARAMETER") tableId: Int): Long = nextId(tableId)
}

private val dummyDoorPrimaryKeyManager = DummyDoorPrimaryKeyManager()

val UmAppDatabase.doorPrimaryKeyManager: DummyDoorPrimaryKeyManager
    get() = dummyDoorPrimaryKeyManager
