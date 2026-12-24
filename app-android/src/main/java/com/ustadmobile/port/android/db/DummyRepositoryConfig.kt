package com.ustadmobile.port.android.db

import android.content.Context
import com.ustadmobile.core.db.UmAppDatabase
import io.ktor.client.HttpClient
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient

class DummyRepositoryConfig private constructor() {
    companion object {
        fun repositoryConfig(
            context: Context,
            endpoint: String,
            nodeId: Long,
            auth: String,
            httpClient: HttpClient,
            okHttpClient: OkHttpClient,
            json: Json,
        ): DummyRepositoryConfig = DummyRepositoryConfig()
    }
}

fun UmAppDatabase.asRepository(config: DummyRepositoryConfig): UmAppDatabase = this
