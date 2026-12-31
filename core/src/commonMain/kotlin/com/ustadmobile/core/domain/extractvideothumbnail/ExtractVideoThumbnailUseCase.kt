package com.ustadmobile.core.domain.extractvideothumbnail

interface ExtractVideoThumbnailUseCase {

    data class VideoThumbnailResult(
        val uri: String,
        val mimeType: String,
    )

    suspend operator fun invoke(
        videoUri: String,
        position: Float,
        destinationFilePath: String,
    ): VideoThumbnailResult

}