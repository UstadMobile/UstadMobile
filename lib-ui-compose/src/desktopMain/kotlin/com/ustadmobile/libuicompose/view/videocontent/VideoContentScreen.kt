package com.ustadmobile.libuicompose.view.videocontent

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ClosedCaption
import androidx.compose.material.icons.filled.PauseCircleOutline
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ustadmobile.core.domain.contententry.getlocalurlforcontent.GetLocalUrlForContentUseCase
import com.ustadmobile.core.util.ext.onActiveLearningSpace
import com.ustadmobile.core.viewmodel.videocontent.VideoContentUiState
import com.ustadmobile.core.viewmodel.videocontent.VideoContentViewModel
import com.ustadmobile.lib.util.getSystemTimeInMillis
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.videoplayer.VideoPlayer
import org.jetbrains.compose.videoplayer.rememberVideoPlayerState
import org.kodein.di.compose.localDI
import org.kodein.di.direct
import org.kodein.di.instance
import kotlin.time.Duration.Companion.seconds
import com.ustadmobile.core.generated.resources.*

/**
 * See https://github.com/caprica/vlcj
 */
@Composable
actual fun VideoContentScreen(
    viewModel: VideoContentViewModel,
) {

    val uiState by viewModel.uiState.collectAsState(VideoContentUiState())
    VideoContentScreen(
        uiState = uiState,
        onPlayStateChanged = viewModel::onPlayStateChanged,
        onCompleted = viewModel::onComplete,
    )
}

@Composable
fun VideoContentScreen(
    uiState: VideoContentUiState,
    onPlayStateChanged: (VideoContentViewModel.MediaPlayState) -> Unit,
    onCompleted: () ->  Unit,
) {
    val mediaFirstUri = uiState.mediaContentInfo?.sources?.firstOrNull()?.uri
    val mediaSrc = mediaFirstUri?.let { uiState.contentManifestMap?.get(it) }?.uri
    val di = localDI()
    val subtitles = uiState.mediaContentInfo?.subtitles
    var subtitlesPopupExpanded by remember {
        mutableStateOf(false)
    }

    var subtitleUri: String? by remember {
        mutableStateOf(null)
    }

    VlcCheck {
        if(mediaSrc != null) {
            val getLocalUrlForContentUseCase: GetLocalUrlForContentUseCase = remember {
                di.onActiveLearningSpace().direct.instance()
            }

            val url = remember(uiState.contentEntryVersionUid, mediaSrc) {
                getLocalUrlForContentUseCase(uiState.contentEntryVersionUid, mediaSrc)
            }

            LaunchedEffect(Unit) {
                subtitleUri = uiState.mediaContentInfo?.subtitles?.firstOrNull()?.let {
                    getLocalUrlForContentUseCase(uiState.contentEntryVersionUid, it.uri)
                }
            }

            val state = rememberVideoPlayerState()
            val progress by state.progress

            val progressVal = state.progress.value
            val totalTime = remember(progressVal.length) {
                if(progressVal.length > 0) {
                    (progressVal.length / 1000).seconds.toString()
                }else {
                    null
                }
            }
            val currentTime = remember(progressVal.timeMillis) {
                if(progressVal.timeMillis >= 0){
                    (progressVal.timeMillis / 1000).seconds.toString()
                }else {
                    null
                }
            }

            LaunchedEffect(state.isResumed, progress) {
                onPlayStateChanged(
                    VideoContentViewModel.MediaPlayState(
                        timestamp = getSystemTimeInMillis(),
                        timeInMillis = progress.timeMillis,
                        totalDuration = progress.length,
                        resumed = state.isResumed,
                    )
                )
            }

            Column {
                VideoPlayer(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1.0f),
                    url = url,
                    subtitleUri = subtitleUri,
                    state = state,
                    onFinish = {
                        onCompleted()
                        state.stopPlayback()
                    }
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = state::toggleResume
                    ) {
                        Icon(
                            if(state.isResumed) Icons.Default.PauseCircleOutline else Icons.Default.PlayCircleOutline,
                            contentDescription = "play/pause - localize me"
                        )
                    }

                    Slider(
                        value = state.progress.value.fraction,
                        onValueChange = { state.seek = it },
                        modifier = Modifier.weight(1f)
                    )

                    if(totalTime != null && currentTime != null) {
                        Text(
                            "$currentTime / $totalTime",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }

                    if(subtitles?.isNotEmpty() == true) {
                        Box(
                            modifier = Modifier.wrapContentSize(Alignment.TopStart)
                        ) {
                            IconButton(
                                onClick = {
                                    subtitlesPopupExpanded = !subtitlesPopupExpanded
                                }
                            ) {
                                Icon(Icons.Default.ClosedCaption, contentDescription = stringResource(Res.string.subtitles))
                            }

                            DropdownMenu(
                                expanded = subtitlesPopupExpanded,
                                onDismissRequest = {
                                    subtitlesPopupExpanded = false
                                },
                            ) {
                                subtitles.forEach {
                                    DropdownMenuItem(
                                        text = { Text(it.title) },
                                        onClick = {
                                            subtitlesPopupExpanded = false
                                            subtitleUri = getLocalUrlForContentUseCase(uiState.contentEntryVersionUid, it.uri)
                                        },
                                        modifier = Modifier.align(Alignment.End)
                                    )
                                }

                                DropdownMenuItem(
                                    text = { Text(stringResource(Res.string.none_key)) },
                                    onClick =  {
                                        subtitlesPopupExpanded = false
                                        subtitleUri = null
                                    }
                                )
                            }
                        }

                    }
                }

                if(!uiState.isFullScreen) {
                    Box(modifier = Modifier.height(180.dp)) {
                        Text(
                            text = uiState.contentEntry?.description ?: "",
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}


