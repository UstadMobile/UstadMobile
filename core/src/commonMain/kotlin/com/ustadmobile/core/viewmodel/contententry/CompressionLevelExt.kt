package com.ustadmobile.core.viewmodel.contententry

import com.ustadmobile.core.domain.compress.CompressionLevel
import org.jetbrains.compose.resources.StringResource
import com.ustadmobile.core.generated.resources.*

val CompressionLevel.stringResource: StringResource
    get() = when(this) {
        CompressionLevel.HIGHEST -> Res.string.compression_highest
        CompressionLevel.HIGH -> Res.string.compression_high
        CompressionLevel.MEDIUM -> Res.string.compression_medium
        CompressionLevel.LOW -> Res.string.compression_low
        CompressionLevel.LOWEST -> Res.string.compression_lowest
        CompressionLevel.NONE -> Res.string.compression_none
    }
