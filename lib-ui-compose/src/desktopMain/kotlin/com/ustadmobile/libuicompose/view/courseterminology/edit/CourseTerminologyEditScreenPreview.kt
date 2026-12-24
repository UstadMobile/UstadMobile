package com.ustadmobile.libuicompose.view.courseterminology.edit

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.runtime.Composable
import com.ustadmobile.core.impl.locale.TerminologyEntry
import com.ustadmobile.core.viewmodel.courseterminology.edit.CourseTerminologyEditUiState
import com.ustadmobile.core.generated.resources.*

@Composable
@Preview
fun CourseTerminologyEditScreenPreview() {
    val uiState = CourseTerminologyEditUiState(
        terminologyTermList = listOf(
            TerminologyEntry(
                id = "1",
                term = "First",
                stringResource = Res.string.teacher
            ),
            TerminologyEntry(
                id = "2",
                term = "Second",
                stringResource = Res.string.student
            ),
            TerminologyEntry(
                id = "3",
                term = "Third",
                stringResource = Res.string.add_a_teacher
            )
        )
    )
    CourseTerminologyEditScreen(uiState)

}
