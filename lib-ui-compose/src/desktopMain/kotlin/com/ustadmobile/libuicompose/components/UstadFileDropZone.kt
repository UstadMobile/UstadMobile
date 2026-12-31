package com.ustadmobile.libuicompose.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.draganddrop.dragAndDropTarget
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draganddrop.DragAndDropEvent
import androidx.compose.ui.draganddrop.DragAndDropTarget
import androidx.compose.ui.draganddrop.DragData
import androidx.compose.ui.draganddrop.dragData
import androidx.compose.ui.unit.dp
import com.ustadmobile.core.generated.resources.*
import com.ustadmobile.libcache.headers.MimeTypeHelper
import org.jetbrains.compose.resources.stringResource
import org.kodein.di.compose.localDI
import org.kodein.di.instance
import java.net.URI
import kotlin.io.path.toPath

@OptIn(ExperimentalComposeUiApi::class, ExperimentalFoundationApi::class)
@Composable
actual fun UstadFileDropZone(
    onFileDropped: (UstadFilePickResult) -> Unit,
    modifier: Modifier,
    content: @Composable () ->  Unit,
) {
    var isDragging by remember {
        mutableStateOf(false)
    }

    val di = localDI()
    val mimeTypeHelper: MimeTypeHelper by di.instance()
    val currentOnFileDropped by rememberUpdatedState(onFileDropped)

    val dropTarget = remember {
        object : DragAndDropTarget {
            override fun onEntered(event: DragAndDropEvent) {
                isDragging = true
            }

            override fun onExited(event: DragAndDropEvent) {
                isDragging = false
            }

            override fun onEnded(event: DragAndDropEvent) {
                isDragging = false
            }

            override fun onDrop(event: DragAndDropEvent): Boolean {
                isDragging = false
                val data = event.dragData() as? DragData.FilesList ?: return false
                val fileUri = data.readFiles().firstOrNull() ?: return false
                val file = URI(fileUri).toPath().toFile()

                currentOnFileDropped(
                    UstadFilePickResult(
                        uri = fileUri,
                        fileName = file.name,
                        size = file.length(),
                        mimeType = mimeTypeHelper.mimeTypeByUri(fileUri),
                    )
                )
                return true
            }
        }
    }

    Box(
        modifier = modifier
            .let {
                if(isDragging) {
                    it.border(width = 2.dp, color = MaterialTheme.colorScheme.primary)
                }else {
                    it
                }
            }
            .dragAndDropTarget(
                shouldStartDragAndDrop = { event -> event.dragData() is DragData.FilesList },
                target = dropTarget,
            )
    ) {
        content()
        if(isDragging) {
            Box(
                modifier = Modifier.background(
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(16.dp)
                ).fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Icon(
                        Icons.Default.FileUpload,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimary
                    )

                    Text(
                        text = stringResource(Res.string.drop_files_to_import),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }
    }
}