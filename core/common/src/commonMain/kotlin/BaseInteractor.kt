interface BaseInteractor {
    suspend fun <T> runMethod(
        method: suspend () -> Result<BaseResponse<T>>,
        onSuccess: suspend (T) -> Unit = {},
        onNullableSuccess: suspend (T?) -> Unit = {},
        onComplete: suspend () -> Unit = {},
        onCompleteBaseResponse: suspend (BaseResponse<*>?) -> Unit = {},
        onError: suspend (Throwable) -> Unit = {},
        onErrorMessage: suspend (String) -> Unit = {},
    ) {
        method().onSuccess { response ->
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
            onError(it)
            onErrorMessage(it.message.orEmpty())
        }
    }
}