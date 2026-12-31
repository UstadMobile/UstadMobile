package com.ustadmobile.door.triggers

import java.sql.Connection

suspend fun Connection.dropDoorTriggersAndReceiveViews(
    triggerFilter: Any? = null,
    functionFilter: Any? = null,
) {
    // Dummy no-op stub for Door triggers cleanup
}
