package com.ustadmobile.core.domain.person.bulkadd


interface BulkAddPersonsFromLocalUriUseCase {

    suspend operator fun invoke(
        uri: String,
        accountPersonUid: Long,
        onProgress: BulkAddPersonsUseCase.BulkAddOnProgress,
    ): BulkAddPersonsUseCase.BulkAddUsersResult

}