package com.ustadmobile.core.paging

import app.cash.paging.PagingSource
import kotlinx.atomicfu.atomic

abstract class DelegatedInvalidationPagingSource<Key : Any, Value : Any>(
    private val invalidationDelegate: PagingSource<*, *>,
) : PagingSource<Key, Value>() {

    private val callbackRegistered = atomic(false)
    private val invalidated = atomic(false)

    private val delegatedInvalidationCallback: () -> Unit = {
        invalidationDelegate.unregisterInvalidatedCallback(delegatedInvalidationCallback)
        if (!invalidated.getAndSet(true)) {
            invalidate()
        }
    }

    protected fun registerInvalidationCallbackIfNeeded() {
        if (!callbackRegistered.getAndSet(true)) {
            invalidationDelegate.registerInvalidatedCallback(delegatedInvalidationCallback)
        }
    }
}
