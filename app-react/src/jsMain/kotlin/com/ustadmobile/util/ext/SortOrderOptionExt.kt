package com.ustadmobile.util.ext

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.impl.locale.StringProviderJs
import com.ustadmobile.core.util.SortOrderOption

fun SortOrderOption.description(
    strings: StringProviderJs
): String {
    return buildString {
        append(strings[fieldMessageId])
        order?.also { orderVal ->
            val orderLabel = if(orderVal) {
                strings[Res.string.ascending]
            }else {
                strings[Res.string.descending]
            }
            append(" ($orderLabel)")
        }
    }
}
