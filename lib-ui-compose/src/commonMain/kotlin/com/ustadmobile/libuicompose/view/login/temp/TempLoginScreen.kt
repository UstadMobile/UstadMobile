package com.ustadmobile.libuicompose.view.login.temp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import com.ustadmobile.core.viewmodel.login.LoginUiState
import com.ustadmobile.core.viewmodel.login.LoginViewModel
import com.ustadmobile.libuicompose.components.UstadVerticalScrollColumn
import com.ustadmobile.libuicompose.util.ext.defaultItemPadding
import kotlinx.coroutines.Dispatchers
import moe.tlaster.precompose.flow.collectAsStateWithLifecycle
import androidx.compose.material3.Text
import org.jetbrains.compose.resources.stringResource
import com.ustadmobile.core.generated.resources.*

@Composable
fun TempLoginScreen(
    viewModel: LoginViewModel
) {
    val uiState: LoginUiState by viewModel.uiState.collectAsStateWithLifecycle(LoginUiState(),
        Dispatchers.Main.immediate)

    TempLoginScreen(
        uiState = uiState,
        onXapiUrlChanged = viewModel::onXapiUrlChanged,
        onAuthorizationHeaderChanged = viewModel::onAuthorizationHeaderChanged,
        onActorJsonChanged = viewModel::onActorJsonChanged,
        onClickLogin = viewModel::onClickXapianLogin
    )
}

@Composable
fun TempLoginScreen(
    uiState: LoginUiState = LoginUiState(),
    onXapiUrlChanged: (String) -> Unit = {},
    onAuthorizationHeaderChanged: (String) -> Unit = {},
    onActorJsonChanged: (String) -> Unit = {},
    onClickLogin: () -> Unit = {}
) {
    UstadVerticalScrollColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            modifier = Modifier
                .testTag("xapi_server_url")
                .defaultItemPadding()
                .fillMaxWidth(),
            value = uiState.xapiUrl,
            onValueChange = onXapiUrlChanged,
            singleLine = true,
            label = { Text(stringResource(Res.string.xapi_server_url)) },
            isError = uiState.xapiUrlError != null
        )

        OutlinedTextField(
            modifier = Modifier
                .testTag("authorization_header")
                .defaultItemPadding()
                .fillMaxWidth(),
            value = uiState.authorizationHeader,
            onValueChange = onAuthorizationHeaderChanged,
            singleLine = true,
            label = { Text(stringResource(Res.string.authorization_header)) },
            isError = uiState.authorizationHeaderError != null
        )

        OutlinedTextField(
            modifier = Modifier
                .testTag("actor_json")
                .defaultItemPadding()
                .fillMaxWidth(),
            value = uiState.actorJson,
            onValueChange = onActorJsonChanged,
            minLines = 2,
            maxLines = 4,
            label = { Text(stringResource(Res.string.actor_json)) },
            isError = uiState.actorJsonError != null
        )

        if (uiState.errorText != null) {
            Text(
                text = uiState.errorText ?: "",
                modifier = Modifier.defaultItemPadding()
            )
        }

        Button(
            onClick = onClickLogin,
            modifier = Modifier
                .testTag("login_button")
                .defaultItemPadding()
                .fillMaxWidth(),
            enabled = uiState.fieldsEnabled
        ) {
            Text(stringResource(Res.string.login))
        }
    }
}
