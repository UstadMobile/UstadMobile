package com.ustadmobile.core.util.graph

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.impl.UstadMobileSystemImpl
import org.jetbrains.compose.resources.StringResource

class MessageIdFormatter(
    val map: Map<String, StringResource>,
    val systemImpl: UstadMobileSystemImpl,
    val context: Any
) : LabelValueFormatter {

    override fun format(option: Any): String {
        return systemImpl.getString(map[(option as String)] ?: Res.string.unset)
    }

    override fun formatAsList(option: List<Any>): List<String> {
        return option.map { format(it) }
    }

}