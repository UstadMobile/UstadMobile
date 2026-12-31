package com.ustadmobile.libuicompose.util.compose

import androidx.compose.runtime.Composable
import com.ustadmobile.core.generated.resources.*
import org.jetbrains.compose.resources.stringResource

@Composable
fun yesNoStringResource(
    yes: Boolean,
): String = stringResource(if(yes) { Res.string.yes } else { Res.string.no })
