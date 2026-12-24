package com.ustadmobile.core.impl.locale

import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.PluralStringResource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.getPluralString

class StringProviderJs(
    locale: String,
) : StringProvider{

    private val cache = mutableMapOf<String, String>()
    private val loading = mutableSetOf<String>()
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    val version = MutableStateFlow(0)

    override fun get(stringResource: StringResource): String {
        return getOrLoad(stringResource.key) { getString(stringResource) }
    }

    fun format(stringResource: StringResource, vararg args: Any): String {
        return get(stringResource).replace(Regex("""%(\d+)\$[ds]""")) { match ->
            args.getOrNull(match.groupValues[1].toInt() - 1)?.toString() ?: match.value
        }
    }

    fun getPlural(pluralsResource: PluralStringResource, number: Int): String {
        return getOrLoad("plural:${pluralsResource.key}:$number") {
            getPluralString(pluralsResource, number, number)
        }
    }

    private fun getOrLoad(key: String, load: suspend () -> String): String {
        return cache[key] ?: run {
            if(loading.add(key)) {
                scope.launch {
                    try {
                        cache[key] = load()
                        version.value++
                    } finally {
                        loading.remove(key)
                    }
                }
            }
            ""
        }
    }

}