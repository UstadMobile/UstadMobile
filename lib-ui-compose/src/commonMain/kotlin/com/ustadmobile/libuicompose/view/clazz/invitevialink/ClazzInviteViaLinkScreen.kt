package com.ustadmobile.libuicompose.view.clazz.invitevialink

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.viewmodel.clazz.invitevialink.ClazzInviteViaLinkUiState
import com.ustadmobile.core.viewmodel.clazz.invitevialink.ClazzInviteViaLinkViewModel
import com.ustadmobile.libuicompose.util.ext.defaultItemPadding
import org.jetbrains.compose.resources.stringResource


@Composable
fun ClazzInviteViaLinkScreen(
    viewModel: ClazzInviteViaLinkViewModel
) {
    val uiState by viewModel.uiState.collectAsState(ClazzInviteViaLinkUiState())

    ClazzInviteViaLinkScreen(
        uiState = uiState,
        onClickCopyLink = viewModel::onClickCopy,
        onClickShareLink = viewModel::onClickShare,
    )
}

@Composable
fun ClazzInviteViaLinkScreen(
    uiState: ClazzInviteViaLinkUiState = ClazzInviteViaLinkUiState(),
    onClickCopyLink: () -> Unit = {},
    onClickShareLink: () -> Unit = {},
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
    )  {

        Text(
            stringResource(Res.string.invite_link_desc),
            modifier = Modifier.defaultItemPadding(),
        )

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth().testTag("invite_code").defaultItemPadding(),
            value = uiState.inviteLink ?: "",
            readOnly = true,
            maxLines = 1,
            onValueChange = { }
        )

        Row(
            modifier = Modifier.defaultItemPadding()
        ) {
            OutlinedButton(
                modifier = Modifier.padding(horizontal = 8.dp),
                onClick = onClickCopyLink,
            ){
                Text(stringResource(Res.string.copy_link))
            }

            if(uiState.showShareLinkButton) {
                OutlinedButton(
                    modifier = Modifier.padding(horizontal = 8.dp),
                    onClick = onClickShareLink
                ) {
                    Text(stringResource(Res.string.share_link))
                }
            }
        }
    }
}
