package com.ustadmobile.core.domain.invite

import com.ustadmobile.core.util.ExceptionWithStringResource
import org.jetbrains.compose.resources.StringResource

class ClazzInviteRedeemException(
    message: String,
    override val stringResource: StringResource,
): Exception(message), ExceptionWithStringResource
