package elyts.ru.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class BrandFavoriteAction {
    @SerialName("add")
    ADD,
    @SerialName("delete")
    DELETE
}