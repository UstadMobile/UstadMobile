package com.ustadmobile.libuicompose.components

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.runtime.Composable
import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.db.dao.ClazzDaoCommon
import com.ustadmobile.core.util.MessageIdOption2

@Composable
@Preview
private fun UstadListFilterChipsHeaderPreview() {
    UstadListFilterChipsHeader(
        filterOptions = listOf(
            MessageIdOption2(Res.string.currently_enrolled, ClazzDaoCommon.FILTER_CURRENTLY_ENROLLED),
            MessageIdOption2(Res.string.past_enrollments, ClazzDaoCommon.FILTER_PAST_ENROLLMENTS),
            MessageIdOption2(Res.string.all, 0),
        ),
        selectedChipId = ClazzDaoCommon.FILTER_CURRENTLY_ENROLLED
    )
}