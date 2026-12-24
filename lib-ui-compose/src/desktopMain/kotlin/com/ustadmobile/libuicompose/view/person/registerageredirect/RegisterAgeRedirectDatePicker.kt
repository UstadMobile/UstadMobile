package com.ustadmobile.libuicompose.view.person.registerageredirect

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import com.ustadmobile.libuicompose.components.UstadDateField
import org.jetbrains.compose.resources.stringResource
import com.ustadmobile.core.generated.resources.*

@Composable
actual fun RegisterAgeRedirectDatePicker(
    date: Long,
    onSetDate: (Long) -> Unit,
    supportingText: @Composable () -> Unit,
    isError: Boolean,
    maxDate: Long,
    onDone: () -> Unit,
) {

    UstadDateField(
        modifier = Modifier.fillMaxWidth(),
        value = date,
        label = {
            Text(stringResource(Res.string.birthday) + "*")
        },
        timeZoneId = "UTC",
        onValueChange = onSetDate,
        supportingText = supportingText,
        isError = isError,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Done
        ),
        keyboardActions = KeyboardActions(
            onDone = {
                onDone()
            }
        )
    )

}