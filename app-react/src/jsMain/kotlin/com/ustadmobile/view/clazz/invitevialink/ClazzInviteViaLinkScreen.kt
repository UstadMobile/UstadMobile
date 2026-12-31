package com.ustadmobile.view.clazz.invitevialink

import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.hooks.collectAsState
import com.ustadmobile.core.hooks.useStringProvider
import com.ustadmobile.core.viewmodel.clazz.invitevialink.ClazzInviteViaLinkUiState
import com.ustadmobile.core.viewmodel.clazz.invitevialink.ClazzInviteViaLinkViewModel
import com.ustadmobile.hooks.useUstadViewModel
import com.ustadmobile.mui.components.UstadStandardContainer
import web.cssom.px
import mui.icons.material.Attachment as AttachmentIcon
import mui.icons.material.ContentCopy as ContentCopyIcon
import mui.material.*
import mui.system.Stack
import mui.system.StackDirection
import mui.system.responsive
import mui.system.sx
import react.FC
import react.Props
import react.create

external interface ClazzInviteViaLinkProps : Props {
    var uiState: ClazzInviteViaLinkUiState
    var onClickCopyLink: () -> Unit
}

val ClazzInviteViaLinkPreview = FC<Props> {
    ClazzInviteViaLinkComponent2 {
        uiState = ClazzInviteViaLinkUiState(
            inviteLink = "http://wwww.ustadmobile.com/ClazzJoin?code=12ASDncd",
        )
    }
}

val ClazzInviteViaLinkScreen = FC<Props> {
    val viewModel = useUstadViewModel { di, savedStateHandle ->
        ClazzInviteViaLinkViewModel(di, savedStateHandle)
    }

    val uiStateVal by viewModel.uiState.collectAsState(ClazzInviteViaLinkUiState())

    ClazzInviteViaLinkComponent2 {
        uiState = uiStateVal
        onClickCopyLink = viewModel::onClickCopy
    }
}

private val ClazzInviteViaLinkComponent2 = FC<ClazzInviteViaLinkProps> { props ->

    val strings = useStringProvider()

    UstadStandardContainer {
        maxWidth = "lg"

        Stack {
            Typography {
                + strings[Res.string.invite_link_desc]
            }

            Box{
                sx {
                    height = 20.px
                }
            }

            Stack {
                direction = responsive(StackDirection.row)
                spacing = responsive(16.px)

                AttachmentIcon()

                Typography {
                    + (props.uiState.inviteLink ?: "")
                }
            }

            Divider { orientation = Orientation.horizontal }

            Box{
                sx {
                    height = 20.px
                }
            }


            Button {
                onClick = { props.onClickCopyLink() }
                variant = ButtonVariant.outlined

                startIcon = ContentCopyIcon.create()

                + strings[Res.string.copy_link].uppercase()
            }

            Box{
                sx {
                    height = 20.px
                }
            }
        }
    }
}