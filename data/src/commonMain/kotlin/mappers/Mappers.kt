package mappers

import BaseResponse

interface Mappers {
    fun <T, R> mapResponse(
        response: T,
        mapper: BaseMapper<T, R>
    ): R {
        return mapper.map(response)
    }

    fun <T, R> mapResponse(
        response: BaseResponse<T>,
        mapper: BaseMapper<T, R>
    ): BaseResponse<R> {
        return BaseResponse(
            status = response.status,
            errorCode = response.errorCode,
            errorMessage = response.errorMessage,
            result = response.result?.let { mapper.map(it) }
        )
    }

    fun mapResponse(response: BaseResponse<Nothing>): BaseResponse<Boolean> {
        return BaseResponse(
            status = response.status,
            errorCode = response.errorCode,
            errorMessage = response.errorMessage,
            result = response.status
        )
    }

    fun <Type> mapResponse(data: Type): BaseResponse<Type> {
        return BaseResponse(
            status = true,
            result = data
        )
    }

    fun <T, R> mapResponseList(
        response: BaseResponse<List<T>>,
        mapper: BaseMapper<T, R>
    ): BaseResponse<List<R>> {
        return BaseResponse(
            status = response.status,
            errorCode = response.errorCode,
            errorMessage = response.errorMessage,
            result = response.result?.map { mapper.map(it) }.orEmpty()
        )
    }
}