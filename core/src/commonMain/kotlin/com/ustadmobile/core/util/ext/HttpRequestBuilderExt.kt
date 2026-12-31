package com.ustadmobile.core.util.ext

import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.SerializationStrategy
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

fun <T> HttpRequestBuilder.setBodyJson(
    json: Json,
    serializer: SerializationStrategy<T>,
    value: T,
) {
    contentType(ContentType.Application.Json)
    setBody(json.encodeToString(serializer, value))
}
