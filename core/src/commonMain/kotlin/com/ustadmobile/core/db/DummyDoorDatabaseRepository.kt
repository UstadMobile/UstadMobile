package com.ustadmobile.core.db

data class DummyDoorRepositoryConfig(
    val nodeId: Long,
)

interface DummyDoorDatabaseRepository {
    val config: DummyDoorRepositoryConfig
    val db: UmAppDatabase

    fun remoteNodeIdOrFake(): Long = config.nodeId
}

val UmAppDatabase.doorWrapperNodeId: Long
    get() = 0L
