package com.ustadmobile.mui.components

import com.ustadmobile.core.db.dao.ClazzDaoCommon
import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.hooks.useStringProvider
import com.ustadmobile.core.util.MessageIdOption2
import web.cssom.Margin
import web.cssom.px
import mui.material.*
import mui.system.sx
import react.FC
import react.Props
import react.ReactNode

external interface UstadListFilterChipsHeaderProps: Props {

    var onClickFilterChip: (MessageIdOption2) -> Unit

    var filterOptions: List<MessageIdOption2>

    var selectedChipId: Int

    var enabled: Boolean?

    //Id which is applied to the box containing the chips
    var id: String?

}

val UstadListFilterChipsHeader = FC<UstadListFilterChipsHeaderProps> { props ->

    val strings = useStringProvider()

    Box {
        id = props.id
        props.filterOptions.forEach { filterOption ->
            Chip {
                disabled = (props.enabled == false)
                variant = if(filterOption.value == props.selectedChipId) {
                    ChipVariant.filled
                }else {
                    ChipVariant.outlined
                }

                sx {
                    margin = Margin(horizontal = 5.px, vertical = 0.px)
                }

                onClick = {
                    props.onClickFilterChip(filterOption)
                }
                label = ReactNode(strings[filterOption.stringResource])
            }
        }
    }
}

val UstadListFilterChipsHeaderPreview = FC<Props> {
    UstadListFilterChipsHeader {
        onClickFilterChip = { }
        filterOptions = listOf(
            MessageIdOption2(Res.string.currently_enrolled, ClazzDaoCommon.FILTER_CURRENTLY_ENROLLED),
            MessageIdOption2(Res.string.past_enrollments, ClazzDaoCommon.FILTER_PAST_ENROLLMENTS),
            MessageIdOption2(Res.string.all, 0)
        )
        selectedChipId = ClazzDaoCommon.FILTER_CURRENTLY_ENROLLED


    }
}