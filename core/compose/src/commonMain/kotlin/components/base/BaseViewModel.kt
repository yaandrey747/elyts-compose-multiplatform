package components.base

import BaseResponse
import com.composegears.tiamat.TiamatViewModel
import extensions.launchSafe
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

abstract class BaseViewModel<State : Any, Action, Event>(defaultState: State) : TiamatViewModel() {

    private val _viewStates = MutableStateFlow(defaultState)

    private val _viewActions = MutableSharedFlow<Action?>()

    private val _isLoading = MutableSharedFlow<Boolean>()

    fun viewStates() = _viewStates.asStateFlow()

    fun viewActions() = _viewActions.asSharedFlow()

    fun isLoading() = _isLoading.asSharedFlow()

    protected var viewState: State
        get() = _viewStates.value
        set(value) {
            _viewStates.value = value
        }

    protected fun updateState(onState: State.() -> State) {
        val newState = _viewStates.value.onState()
        _viewStates.value = newState
    }

    protected fun sendAction(onAction: () -> Action?) {
        if (viewActionJob?.isActive == true) return
        viewActionJob = launchViewModelScope {
            _viewActions.emit(onAction())
            delay(500)
        }
    }

    private var viewActionJob: Job? = null
    protected var viewAction: Action?
        get() = _viewActions.replayCache.last()
        set(value) {
            if (viewActionJob?.isActive == true) return
            viewActionJob = launchViewModelScope {
                _viewActions.emit(value)
                delay(500)
            }
        }

    protected var isLoading: Boolean
        get() = _isLoading.replayCache.lastOrNull() ?: false
        set(value) {
            launchViewModelScope {
                _isLoading.emit(value)

            }
        }

    abstract fun obtainEvent(viewEvent: Event)

    /**
     * Convenient method to perform work in [viewModelScope] scope.
     */
    protected fun launchViewModelScope(
        coroutineContext: CoroutineContext = EmptyCoroutineContext,
        block: suspend CoroutineScope.() -> Unit
    ): Job = viewModelScope.launch(context = coroutineContext, block = block)

    /**
     * Безопасный запуск корутины с обработкой исключения
     */
    protected fun launchSafeViewModelScope(
        errorHandler: suspend (exception: Exception) -> Unit,
        block: suspend CoroutineScope.() -> Unit,
    ): Job = viewModelScope.launchSafe(errorHandler = errorHandler, block = block)


    protected fun <T> runMethod(
        method: suspend () -> Result<BaseResponse<T>>,
        onSuccess: (T) -> Unit = {},
        onNullableSuccess: (T?) -> Unit = {},
        onLoading: (Boolean) -> Unit = {},
        onComplete: () -> Unit = {},
        onCompleteBaseResponse: (BaseResponse<*>?) -> Unit = {},
        onError: (Throwable) -> Unit = {},
        onErrorMessage: (String) -> Unit = {},
    ) {
        viewModelScope.launch {
            onLoading(true)
            method().onSuccess { response ->
                onLoading(false)
                when (response.status) {
                    true -> {
                        response.result?.let { onSuccess(it) }
                        onNullableSuccess(response.result)
                    }

                    false -> onErrorMessage(response.errorMessage.orEmpty())
                    else -> {
                        onComplete()
                        onCompleteBaseResponse(response)
                    }
                }
            }.onFailure {
                onComplete()
                onLoading(false)
                onError(it)
                onErrorMessage(it.message.orEmpty())
            }
        }
    }

    protected fun startLoading() {
        isLoading = true
    }

    protected fun stopLoading() {
        isLoading = false
    }

    protected open fun onBackPressed(action: Action) {
        viewAction = action
    }
}