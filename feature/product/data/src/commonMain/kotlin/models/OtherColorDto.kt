package models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class OtherColorDto(
    val id: String? = null,
    @SerialName("color_hex")
    val colorHex: String? = null,
    @SerialName("color_value")
    val colorValue: String? = null,
    @SerialName("color_xml")
    val colorXml: String? = null,
    @SerialName("image_url")
    val imageUrl: String? = null,
)