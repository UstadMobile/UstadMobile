package com.ustadmobile.libuicompose.view.deleteditem.list

import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.InsertDriveFile
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.viewmodel.deleteditem.delItemContentTypeStringResource
import com.ustadmobile.lib.db.entities.DeletedItem
import com.ustadmobile.libuicompose.components.UstadTooltipBox
import com.ustadmobile.libuicompose.util.rememberFormattedDateTime
import org.jetbrains.compose.resources.stringResource
import kotlinx.datetime.TimeZone

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DeletedItemListItem(
    deletedItem: DeletedItem?,
    onClickRestore: (DeletedItem) -> Unit = { },
    onClickDeletePermanently: (DeletedItem) -> Unit = { }
) {
    val deletedTime = rememberFormattedDateTime(
        timeInMillis = deletedItem?.delItemTimeDeleted ?: 0,
        timeZoneId = TimeZone.currentSystemDefault().id,
    )

    ListItem(
        headlineContent = {
            Text(
                deletedItem?.delItemName ?: "",
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        supportingContent = {
            FlowRow {
                deletedItem?.delItemContentTypeStringResource?.also {
                    Text("${stringResource(Res.string.type)}: ${stringResource(it)}")
                }

                Spacer(Modifier.width(8.dp))

                Text("${stringResource(Res.string.deleted)}: $deletedTime")
            }
        },
        leadingContent = {
            if(deletedItem?.delItemIsFolder == true) {
                Icon(Icons.Default.Folder, contentDescription = null)
            }else {
                Icon(Icons.Default.InsertDriveFile, contentDescription = null)
            }
        },
        trailingContent = {
            Row {
                UstadTooltipBox(
                    tooltipText = stringResource(Res.string.restore)
                ) {
                    IconButton(
                        onClick = {
                            deletedItem?.also(onClickRestore)
                        }
                    ) {
                        Icon(
                            Icons.Default.Restore,
                            contentDescription = stringResource(Res.string.restore)
                        )
                    }
                }

                UstadTooltipBox(
                    tooltipText = stringResource(Res.string.delete_permanently)
                ) {
                    IconButton(
                        onClick = {
                            deletedItem?.also(onClickDeletePermanently)
                        }
                    ) {
                        Icon(
                            Icons.Default.DeleteForever,
                            contentDescription = stringResource(Res.string.delete_permanently)
                        )
                    }
                }
            }
        }
    )
}