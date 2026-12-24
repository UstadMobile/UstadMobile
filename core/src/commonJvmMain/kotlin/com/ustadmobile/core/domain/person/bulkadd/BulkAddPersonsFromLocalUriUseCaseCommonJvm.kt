package com.ustadmobile.core.domain.person.bulkadd

import com.ustadmobile.core.uri.UriHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.io.readString

class BulkAddPersonsFromLocalUriUseCaseCommonJvm(
    private val bulkAddPersonsUseCase: BulkAddPersonsUseCase,
    private val uriHelper: UriHelper,
): BulkAddPersonsFromLocalUriUseCase {

    override suspend fun invoke(
        uri: String,
        accountPersonUid: Long,
        onProgress: BulkAddPersonsUseCase.BulkAddOnProgress,
    ): BulkAddPersonsUseCase.BulkAddUsersResult {
        val csvString = withContext(Dispatchers.IO) {
            val size = uriHelper.getSize(uri.toString())
            if(size > MAX_IMPORT_SIZE) {
                throw IllegalArgumentException("File too big")
            }

            uriHelper.openSource(uri.toString()).use {
                it.readString()
            }
        }

        return bulkAddPersonsUseCase(
            csv = csvString,
            onProgress = onProgress,
        )
    }

    companion object {

        //Limit to 10MB
        const val MAX_IMPORT_SIZE = (10 * 1024 * 1024)

    }
}