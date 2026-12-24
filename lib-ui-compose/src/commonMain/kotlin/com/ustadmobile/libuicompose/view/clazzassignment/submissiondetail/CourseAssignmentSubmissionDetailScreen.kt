package com.ustadmobile.libuicompose.view.clazzassignment.submissiondetail

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.core.viewmodel.clazzassignment.submissiondetail.CourseAssignmentSubmissionDetailUiState
import com.ustadmobile.core.viewmodel.clazzassignment.submissiondetail.CourseAssignmentSubmissionDetailViewModel
import com.ustadmobile.libuicompose.components.UstadHtmlText
import com.ustadmobile.libuicompose.components.UstadVerticalScrollColumn
import com.ustadmobile.libuicompose.util.ext.defaultItemPadding
import com.ustadmobile.libuicompose.util.rememberFormattedDateTime
import org.jetbrains.compose.resources.stringResource
import kotlinx.datetime.TimeZone
import moe.tlaster.precompose.flow.collectAsStateWithLifecycle

@Composable
fun CourseAssignmentSubmissionDetailScreen(
    viewModel: CourseAssignmentSubmissionDetailViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle(
        CourseAssignmentSubmissionDetailUiState()
    )

    CourseAssignmentSubmissionDetailScreen(uiState)
}

@Composable
fun CourseAssignmentSubmissionDetailScreen(
    uiState: CourseAssignmentSubmissionDetailUiState
) {
    val timeZone = remember {
        TimeZone.currentSystemDefault().id
    }
    UstadVerticalScrollColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        val receivedTimeFormatted = rememberFormattedDateTime(
            uiState.submission?.casTimestamp ?: 0,
            timeZoneId = timeZone
        )
        ListItem(
            leadingContent = {
                 Icon(Icons.Default.Schedule, contentDescription = null)
            },
            headlineContent = {
                Text(receivedTimeFormatted)
            },
            supportingContent = {
                Text(stringResource(Res.string.time_submitted))
            }
        )

        UstadHtmlText(
            html = uiState.submission?.casText ?: "",
            modifier = Modifier.defaultItemPadding()
        )
    }
}