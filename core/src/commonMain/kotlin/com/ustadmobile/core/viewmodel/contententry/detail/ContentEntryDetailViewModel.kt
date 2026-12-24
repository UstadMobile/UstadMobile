package com.ustadmobile.core.viewmodel.contententry.detail

import com.ustadmobile.core.impl.appstate.TabItem
import com.ustadmobile.core.impl.nav.UstadSavedStateHandle
import com.ustadmobile.core.viewmodel.DetailViewModel
import com.ustadmobile.core.viewmodel.contententry.detailoverviewtab.ContentEntryDetailOverviewViewModel
import com.ustadmobile.lib.db.entities.Clazz
import kotlinx.coroutines.flow.MutableStateFlow
import org.kodein.di.DI
import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.viewmodel.contententry.detailattemptlisttab.ContentEntryDetailAttemptsPersonListViewModel
import kotlinx.coroutines.flow.asStateFlow

data class ContentEntryDetailUiState(
    val tabs: List<TabItem> = emptyList()
)

class ContentEntryDetailViewModel(
    di: DI,
    savedStateHandle: UstadSavedStateHandle,
) : DetailViewModel<Clazz>(di, savedStateHandle, ContentEntryDetailOverviewViewModel.DEST_NAME){

    private val _uiState = MutableStateFlow(
        ContentEntryDetailUiState(
            listOf(
                TabItem(
                    viewName = ContentEntryDetailOverviewViewModel.DEST_NAME,
                    args = buildMap {
                        putAllFromSavedStateIfPresent(PASS_THROUGH_ARGS)
                    },
                    label = systemImpl.getString(Res.string.overview)
                ),
                TabItem(
                    viewName = ContentEntryDetailAttemptsPersonListViewModel.DEST_NAME,
                    args = buildMap {
                        putAllFromSavedStateIfPresent(PASS_THROUGH_ARGS)
                    },
                    label = systemImpl.getString(Res.string.attempts)

                )
            )
        )
    )

    val uiState = _uiState.asStateFlow()


    companion object {
        const val DEST_NAME = "ContentEntry"

        //Arguments that are passed through to child tabs
        private val PASS_THROUGH_ARGS = listOf(ARG_ENTITY_UID, ARG_CLAZZUID,
            ARG_PARENT_UID, ARG_COURSE_BLOCK_UID)

    }

}