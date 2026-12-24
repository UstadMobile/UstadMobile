package com.ustadmobile.core.util

import org.jetbrains.compose.resources.StringResource
import com.ustadmobile.core.generated.resources.*

/**
 * There are various options in the app where we have an integer flag of some kind (e.g.
 * SORT_BY_NAME_ASC) and a corresponding Res.string.that represents this value to the user e.g.
 * Res.string.sort_by_name_asc . This is often used in dropdowns, menu chips, sort options, etc.
 *
 * This is a basic data class to encapsulate such options.
 */
data class MessageIdOption2(val stringResource: StringResource, val value: Int) {
    companion object {

        val UNSET_VALUE = -1

        val UNSET = MessageIdOption2(Res.string.unset, UNSET_VALUE)

    }
}
