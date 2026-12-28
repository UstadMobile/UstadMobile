package com.ustadmobile.core.db

import kotlin.reflect.KClass

object DummyDatabaseBuilder {
    fun <T : Any> databaseBuilder(
        context: Any?,
        dbClass: KClass<T>,
        dbName: String,
        nodeId: Long = 0L,
    ): Builder<T> = Builder()

    fun <T : Any> databaseBuilder(
        dbClass: KClass<T>,
        dbName: String,
        nodeId: Long = 0L,
    ): Builder<T> = Builder()

    fun <T : Any> databaseBuilder(
        dbClass: KClass<T>,
        dbUrl: String,
        dbUsername: String? = null,
        dbPassword: String? = null,
        nodeId: Long = 0L,
    ): Builder<T> = Builder()

    class Builder<T : Any> {
        fun addSyncCallback(nodeIdAndAuth: NodeIdAndAuth) = this

        fun addCallback(callback: Any) = this

        fun addMigrations(vararg migrations: Any) = this

        fun build(): T = error("Dummy database builder cannot create a database")
    }
}
