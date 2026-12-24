package com.ustadmobile.libuicompose.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Group
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import com.ustadmobile.core.util.ext.filterByFlags
import com.ustadmobile.lib.db.entities.Person
import com.ustadmobile.lib.db.entities.PersonPicture
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import com.ustadmobile.core.generated.resources.*

@Composable
fun UstadPermissionListItem(
    value: Long,
    permissionLabels: List<Pair<StringResource, Long>>,
    headlineContent: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    toPerson: Person? = null,
    toPersonPicture: PersonPicture? = null,
    onClickDelete: (() -> Unit)? = null,
) {
    val filteredList = permissionLabels.filterByFlags(value)
    val permissionStr = buildString {
        filteredList.forEachIndexed {  index, it ->
            append(stringResource(it.first))
            if(index < filteredList.size - 1)
                append(", ")
        }
    }

    ListItem(
        modifier = modifier,
        headlineContent = headlineContent,
        supportingContent = {
            Text(
                text = permissionStr, maxLines = 2, overflow = TextOverflow.Ellipsis
            )
        },
        leadingContent = {
            if(toPerson != null) {
                UstadPersonAvatar(
                    personUid = toPerson.personUid,
                    pictureUri = toPersonPicture?.personPictureThumbnailUri,
                    personName = toPerson.fullName(),
                )
            }else {
                Icon(
                    Icons.Default.Group, contentDescription = null
                )
            }
        },
        trailingContent = onClickDelete?.let { onClickDeleteFn ->
            {
                UstadTooltipBox(
                    tooltipText = stringResource(Res.string.delete)
                ) {
                    IconButton(
                        onClick = onClickDeleteFn
                    ) {
                        Icon(Icons.Default.Delete, contentDescription = stringResource(Res.string.delete))
                    }
                }
            }
        }
    )
}