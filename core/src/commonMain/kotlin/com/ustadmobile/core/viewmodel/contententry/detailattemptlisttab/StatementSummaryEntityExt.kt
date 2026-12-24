package com.ustadmobile.core.viewmodel.contententry.detailattemptlisttab

import org.jetbrains.compose.resources.StringResource
import com.ustadmobile.core.generated.resources.*

val StatementSummaryEntity.descriptionStringRes: StringResource
    get() {
        return when {
            successful == true -> Res.string.passed
            successful == false -> Res.string.failed
            completed -> Res.string.completed
            else -> Res.string.incomplete
        }
    }
