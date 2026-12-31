package com.ustadmobile.core.db

interface NodeIdAuthCache {
    suspend fun verify(nodeId: Long, auth: String): Boolean
}

class DummyNodeIdAuthCache : NodeIdAuthCache {
    override suspend fun verify(nodeId: Long, auth: String): Boolean {
        throw UnsupportedOperationException(
            "Node ID authentication is unavailable while the Door auth cache is removed"
        )
    }
}
