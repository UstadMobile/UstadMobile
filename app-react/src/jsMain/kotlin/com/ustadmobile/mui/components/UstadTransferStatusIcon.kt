package com.ustadmobile.mui.components

import com.ustadmobile.lib.db.composites.TransferJobItemStatus
import react.FC
import mui.icons.material.Sync as SyncIcon
import mui.icons.material.Schedule as ScheduleIcon
import mui.icons.material.Error as ErrorIcon
import mui.icons.material.DownloadDone as DownloadDoneIcon
import mui.icons.material.Cancel as CancelIcon
import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.hooks.useStringProvider
import mui.material.SvgIconProps
import react.create
import react.dom.aria.ariaLabel

external interface UstadTransferStatusIconProps: SvgIconProps {
    var transferJobItemStatus: TransferJobItemStatus
}

val UstadTransferStatusIcon = FC<UstadTransferStatusIconProps> {props ->
    val strings = useStringProvider()
    val (icon, stringResource) = when(props.transferJobItemStatus) {
        TransferJobItemStatus.IN_PROGRESS -> SyncIcon to Res.string.in_progress
        TransferJobItemStatus.QUEUED -> ScheduleIcon to Res.string.queued
        TransferJobItemStatus.FAILED -> ErrorIcon to Res.string.failed
        TransferJobItemStatus.COMPLETE -> DownloadDoneIcon to Res.string.completed
        TransferJobItemStatus.CANCELLED -> CancelIcon to Res.string.canceled
    }

    +icon.create {
        + props
        ariaLabel = strings[stringResource]
    }
}

