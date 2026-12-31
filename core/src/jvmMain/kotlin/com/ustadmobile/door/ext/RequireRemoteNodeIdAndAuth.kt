package com.ustadmobile.door.ext

import com.ustadmobile.core.db.NodeIdAndAuth
import io.ktor.server.application.ApplicationCall

fun ApplicationCall.requireRemoteNodeIdAndAuth(): NodeIdAndAuth {
    val nodeId = request.headers["nodeId"]?.toLongOrNull()
        ?: request.queryParameters["nodeId"]?.toLongOrNull()
        ?: request.headers["fromNode"]?.toLongOrNull()
        ?: 0L
    val nodeAuth = request.headers["nodeAuth"]
        ?: request.queryParameters["nodeAuth"]
        ?: request.headers["auth"]
        ?: ""
    return NodeIdAndAuth(nodeId, nodeAuth)
}
