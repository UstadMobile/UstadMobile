package com.ustadmobile.core.domain.storage

import com.ustadmobile.core.generated.resources.*

class GetOfflineStorageOptionsUseCaseAndroid(
    private val getAndroidSdCardDirUseCase: GetAndroidSdCardDirUseCase,
): GetOfflineStorageOptionsUseCase {

    private val internalStorage = OfflineStorageOption(
        label = Res.string.phone_memory,
        value = INTERNAL,
    )

    override fun invoke(): List<OfflineStorageOption> {
        return if(getAndroidSdCardDirUseCase() != null) {
            listOf(
                internalStorage,
                OfflineStorageOption(Res.string.memory_card, EXTERNAL),
            )
        }else {
            listOf(internalStorage)
        }
    }

    companion object {

        const val INTERNAL = "internal"

        const val EXTERNAL = "external"

    }
}