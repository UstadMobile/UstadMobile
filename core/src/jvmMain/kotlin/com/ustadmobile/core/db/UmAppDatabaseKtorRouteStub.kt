package com.ustadmobile.core.db

import com.ustadmobile.door.http.DummyDoorHttpServerConfig
import io.ktor.server.application.ApplicationCall
import io.ktor.server.routing.Route

fun Route.UmAppDatabase_KtorRoute(
    config: DummyDoorHttpServerConfig? = null,
    dbFn: (ApplicationCall) -> UmAppDatabase,
) {
    // Dummy Ktor route stub for legacy Door database HTTP server route
}
