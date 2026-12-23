package elyts.ru.models

import kotlinx.serialization.Serializable

@Serializable
internal data class CityItemDto(
    val id: String? = null,
    val title: String? = null,
    val region: String? = null,
)
