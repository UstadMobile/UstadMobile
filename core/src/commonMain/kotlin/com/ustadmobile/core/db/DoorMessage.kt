package com.ustadmobile.core.db

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

@Serializable
data class DoorReplicationEntity(
    val tableId: Int,
    val orUid: Long,
    val entity: JsonObject,
)

@Serializable
data class DoorMessage(
    val what: Int,
    val fromNode: Long,
    val toNode: Long,
    val replications: List<DoorReplicationEntity>,
) {
    companion object {
        const val WHAT_REPLICATION_PUSH = 1
        const val WHAT_REPLICATION_PULL = 2
    }
}
