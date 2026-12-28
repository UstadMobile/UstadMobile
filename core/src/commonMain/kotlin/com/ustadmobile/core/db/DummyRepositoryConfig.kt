package com.ustadmobile.core.db

import kotlinx.serialization.json.Json

class DummyRepositoryConfig private constructor() {
    companion object {
        fun repositoryConfig(
            context: Any?,
            endpoint: String,
            nodeId: Long,
            auth: String,
            httpClient: Any?,
            okHttpClient: Any?,
            json: Json,
        ): DummyRepositoryConfig = DummyRepositoryConfig()
    }
}

fun UmAppDatabase.asRepository(config: DummyRepositoryConfig): UmAppDatabase = this
