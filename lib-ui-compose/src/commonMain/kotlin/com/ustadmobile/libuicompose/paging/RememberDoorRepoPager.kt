package com.ustadmobile.libuicompose.paging

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingSource
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.ustadmobile.core.paging.PagingSourceWithHttpLoader
import com.ustadmobile.core.paging.RefreshCommand
import io.github.aakira.napier.Napier
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch
import java.util.concurrent.atomic.AtomicReference

class SimpleOffsetLimitMediator(
    private val onRemoteLoad: (offset: Int, limit: Int) -> Unit,
) {
    data class OffsetLimitMediatorState(
        val loadingStarted: Boolean = false,
        val loadingRangesInProgress: Set<IntRange> = emptySet(),
    )

    private val _state = MutableStateFlow(OffsetLimitMediatorState())
    val state: StateFlow<OffsetLimitMediatorState> = _state

    fun onLoad(offset: Int, limit: Int) {
        val range: IntRange = offset until (offset + limit)
        val current = _state.value
        _state.value = current.copy(
            loadingStarted = true,
            loadingRangesInProgress = current.loadingRangesInProgress.plusElement(range)
        )
        onRemoteLoad(offset, limit)
    }

    fun invalidate() {
        _state.value = OffsetLimitMediatorState()
    }

    fun cancel() {
        _state.value = OffsetLimitMediatorState()
    }
}

class DoorRepositoryPagerResult<T : Any>(
    val pager: Pager<Int, T>,
    val lazyPagingItems: LazyPagingItems<T>,
    val mediatorState: SimpleOffsetLimitMediator.OffsetLimitMediatorState,
) {
    val isSettledEmpty: Boolean
        get() = lazyPagingItems.itemCount == 0 && mediatorState.loadingStarted &&
                mediatorState.loadingRangesInProgress.isEmpty()
}

@Composable
fun <T : Any> rememberDoorRepositoryPager(
    pagingSourceFactory: () -> PagingSource<Int, T>,
    refreshCommandFlow: Flow<RefreshCommand>,
    config: PagingConfig = PagingConfig(20, maxSize = 200),
    refreshCommandTimeout: Long = 2_000,
): DoorRepositoryPagerResult<T> {
    val currentPagingSource: AtomicReference<PagingSource<*, *>?> = remember {
        AtomicReference(null)
    }

    var pagingSourceFactoryState by remember {
        mutableStateOf(pagingSourceFactory)
    }

    // Scope used to call suspend loadHttp from the non-suspend onRemoteLoad callback
    val scope = remember { CoroutineScope(Dispatchers.Main) }

    DisposableEffect(Unit) {
        onDispose {
            scope.cancel()
        }
    }

    @Suppress("UNCHECKED_CAST")
    val offsetLimitMediator = remember {
        SimpleOffsetLimitMediator(
            onRemoteLoad = { offset, limit ->
                Napier.v { "rememberDoorRepositoryPager: fetch remote offset=$offset limit=$limit" }
                scope.launch {
                    (currentPagingSource.get() as? PagingSourceWithHttpLoader<Int>)?.loadHttp(
                        app.cash.paging.PagingSourceLoadParamsRefresh(offset, limit, false)
                    )
                }
            }
        )
    }

    val mediatorState by offsetLimitMediator.state.collectAsState(
        SimpleOffsetLimitMediator.OffsetLimitMediatorState()
    )

    LaunchedEffect(pagingSourceFactory) {
        if (pagingSourceFactoryState !== pagingSourceFactory) {
            Napier.v {
                "rememberDoorRepositoryPager: new pagingSourceFactory set, invalidating offset limit mediator"
            }
            offsetLimitMediator.invalidate()
            pagingSourceFactoryState = pagingSourceFactory
        }
    }

    val pager = remember(pagingSourceFactory) {
        Pager(
            config = config,
            pagingSourceFactory = pagingSourceFactory,
        )
    }

    val lazyPagingItems = pager.flow.collectAsLazyPagingItems()

    LaunchedEffect(refreshCommandFlow) {
        refreshCommandFlow.filter {
            System.currentTimeMillis() - it.time < refreshCommandTimeout
        }.collect {
            Napier.d("rememberDoorRepositoryPager: refresh")
            offsetLimitMediator.invalidate()
            currentPagingSource.get()?.invalidate()
        }
    }

    return DoorRepositoryPagerResult(pager, lazyPagingItems, mediatorState)
}