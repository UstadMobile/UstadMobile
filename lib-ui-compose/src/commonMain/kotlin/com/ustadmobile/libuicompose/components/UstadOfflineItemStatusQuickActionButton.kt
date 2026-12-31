package com.ustadmobile.libuicompose.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.ustadmobile.lib.db.composites.OfflineItemAndState
import com.ustadmobile.core.generated.resources.*
import org.jetbrains.compose.resources.stringResource

@Composable
fun UstadOfflineItemStatusQuickActionButton(
    state: OfflineItemAndState?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val label = when {
        state?.readyForOffline == true -> Res.string.remove
        state?.activeDownload != null -> Res.string.cancel
        else -> Res.string.download
    }

    UstadQuickActionButton(
        iconContent = {
            UstadOfflineItemStatusIcon(state)
        },
        labelText = stringResource(label),
        onClick = onClick,
        modifier = modifier,
    )
}