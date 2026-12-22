package com.ustadmobile.core.domain.contententry.getmetadatafromuri

import com.ustadmobile.core.account.LearningSpace
import com.ustadmobile.core.contentformats.ContentImportersManager
import com.ustadmobile.core.contentjob.MetadataResult

class ContentEntryGetMetaDataFromUriUseCaseCommonJvm(
    private val importersManager: ContentImportersManager
): ContentEntryGetMetaDataFromUriUseCase {

    override suspend fun invoke(
        contentUri: String,
        fileName: String?,
        learningSpace: LearningSpace,
        onProgress: (ContentEntryGetMetadataStatus) -> Unit
    ): MetadataResult {
        return importersManager.extractMetadata(
            uri = contentUri.toString(),
            originalFilename = fileName
        ) ?: throw UnsupportedContentException(importersManager.supportedFormatNames().joinToString())
    }
}