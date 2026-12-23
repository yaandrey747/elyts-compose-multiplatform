package models.btn

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class BtnDto(
    val id: String? = null,
    val title: String? = null,
    @SerialName("sub_title")
    val subtitle: String? = null,
)