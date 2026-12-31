package com.ustadmobile.core.domain.blob.openblob

import com.ustadmobile.core.io.ext.parseKmpUriStringToFile

import com.ustadmobile.core.domain.cachestoragepath.GetStoragePathForUrlUseCase
import com.ustadmobile.lib.util.getSystemTimeInMillis
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.awt.Desktop
import java.io.File

class OpenBlobUseCaseJvm(
    private val getStoragePathForUrlUseCase: GetStoragePathForUrlUseCase,
    private val rootTmpDir: File
) : OpenBlobUseCase {

    override suspend fun invoke(
        item: OpenBlobItem,
        onProgress: (bytesTransferred: Long, totalBytes: Long) ->  Unit,
        intent: OpenBlobUseCase.OpenBlobIntent,
    ) = withContext(Dispatchers.IO){
        val storageFileUri = getStoragePathForUrlUseCase(
            url = item.uri,
            onStateChange = {
                onProgress(it.bytesTransferred, it.totalBytes)
            },
            inflateToTmpFileIfCompressed = true,
        )

        //Do not directly open the file from the cache dir - if opened using an editing program,
        //this would corrupt the cache
        val openFromDir = File(rootTmpDir, "open-${getSystemTimeInMillis()}")
        openFromDir.mkdirs()
        val openFromFile = File(openFromDir, item.fileName)
        val storageFile = storageFileUri.fileUri.parseKmpUriStringToFile()
        storageFile.copyTo(openFromFile)
        Desktop.getDesktop().open(openFromFile)
    }
}