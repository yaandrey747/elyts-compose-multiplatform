import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class PaginationResponse<T>(
    val pagination: PaginationDto? = null,
): BaseResponse<T>()

@Serializable
data class PaginationDto(
    val limit: Int?,
    val totalCount: Int?,
    @SerialName("PAGEN_1") val pagenOne: Int?,
    val totalPageCount: Int?,
)

@Serializable
open class BaseResponse<T>(
    val status: Boolean? = null,
    @SerialName("error_code") val errorCode: Int? = null,
    @SerialName("error_message") val errorMessage: String? = null,
    val result: T? = null
) {
    fun <T> copy(
        result: T?,
        code: Int? = errorCode,
        message: String? = errorMessage,
    ) = BaseResponse(status, code, message, result)
}

fun <T> BaseResponse<T>.onSuccess(block: (T) -> Unit): BaseResponse<T> {
    if (status == true && result != null) block(result)
    return this
}

fun <T> BaseResponse<T>.onFailure(block: (code: Int?, errorMessage: String?) -> Unit): BaseResponse<T> {
    if (status == false) block(errorCode, errorMessage)
    return this
}

fun <T> BaseResponse<T>.resultOrThrow(): T {
    return when {
        status == false -> throw IllegalArgumentException(errorMessage)
        result == null -> throw NullPointerException(errorMessage)
        else -> result
    }
}
