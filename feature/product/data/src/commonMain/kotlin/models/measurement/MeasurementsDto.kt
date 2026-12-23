package models.measurement

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class MeasurementsDto(
    @SerialName("title_block")
    val titleBlock: String? = null,
    val elements: List<MeasurementDto>? = null
)
