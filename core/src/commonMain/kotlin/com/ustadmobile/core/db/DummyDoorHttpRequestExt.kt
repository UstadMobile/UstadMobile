package com.ustadmobile.core.db

import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.header

fun HttpRequestBuilder.doorNodeIdHeader(db: UmAppDatabase) {
    header("X-nid", db.doorWrapperNodeId)
}

fun HttpRequestBuilder.doorNodeAndVersionHeaders(db: UmAppDatabase) {
    doorNodeIdHeader(db)
}
