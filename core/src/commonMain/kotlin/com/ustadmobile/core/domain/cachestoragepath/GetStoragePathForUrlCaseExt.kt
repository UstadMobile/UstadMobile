package com.ustadmobile.core.domain.cachestoragepath

import com.ustadmobile.core.io.ext.isRemote

suspend fun GetStoragePathForUrlUseCase.getLocalUriIfRemote(
    uri: String
) : String {
    return if(uri.isRemote()) {
        invoke(url = uri.toString()).fileUri
    }else {
        uri
    }
}