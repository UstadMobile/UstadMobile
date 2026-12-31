package com.ustadmobile.core.impl.locale

import org.jetbrains.compose.resources.StringResource
import kotlinx.coroutines.runBlocking
import org.jetbrains.compose.resources.getString
import java.util.Locale

class StringProviderJvm(private val locale: Locale) : StringProvider{

    // TODO: Remove runBlocking and make StringProvider.get() suspend to support Compose Resources without blocking the thread.

    override fun get(stringResource: StringResource): String {
        return runBlocking { getString(stringResource) }
    }

}