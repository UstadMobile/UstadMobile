package com.ustadmobile.libuicompose.util.ext

import androidx.compose.runtime.Composable
import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.util.SortOrderOption
import org.jetbrains.compose.resources.stringResource

/**
 * Description of sort order option - used in both UstadListSortHeader and UstadSortOptionsBottomSheet
 */
@Composable
fun SortOrderOption.description() : String  {
    return buildString {
        append(stringResource(fieldMessageId))
        order?.also { orderVal ->
            append(" (")
            if(orderVal) {
                append(stringResource(Res.string.ascending))
            }else {
                append(stringResource(Res.string.descending))
            }
            append(")")
        }
    }
}