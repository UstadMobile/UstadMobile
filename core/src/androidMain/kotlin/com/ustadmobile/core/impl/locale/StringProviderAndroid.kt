package com.ustadmobile.core.impl.locale

import android.content.Context
import org.jetbrains.compose.resources.StringResource
import kotlinx.coroutines.runBlocking
import org.jetbrains.compose.resources.getString

class StringProviderAndroid(private val appContext: Context): StringProvider {
    override fun get(stringResource: StringResource): String {
        return runBlocking { getString(stringResource) }
    }

}