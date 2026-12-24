package com.ustadmobile.port.android.db

import android.content.Context
import com.ustadmobile.core.db.NodeIdAndAuth
import kotlin.reflect.KClass

object DummyDatabaseBuilder {
    fun <T : Any> databaseBuilder(
        context: Context,
        dbClass: KClass<T>,
        dbName: String,
        nodeId: Long,
    ): Builder<T> = Builder()

    class Builder<T : Any> {
        fun addSyncCallback(nodeIdAndAuth: NodeIdAndAuth) = this

        fun addCallback(callback: Any) = this

        fun addMigrations(vararg migrations: Any) = this

        fun build(): T = error("Dummy database builder cannot create a database")
    }
}
