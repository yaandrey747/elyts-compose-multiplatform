package data.models.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CheckUpdateAppResponse(
    @SerialName("link_app") val linkApp: String?,
    @SerialName("text_update") val textUpdate: String?,
    val critical: Boolean?
)
