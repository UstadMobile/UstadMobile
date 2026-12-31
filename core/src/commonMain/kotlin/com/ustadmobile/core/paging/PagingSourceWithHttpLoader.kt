package com.ustadmobile.core.paging

import app.cash.paging.PagingSourceLoadParams

interface PagingSourceWithHttpLoader<Key : Any> {

    suspend fun loadHttp(params: PagingSourceLoadParams<Key>): Boolean
}
