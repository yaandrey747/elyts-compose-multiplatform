package models.measurement

import kotlinx.serialization.Serializable

@Serializable
internal data class MeasurementDto(
    val title: String? = null,
    val value: String? = null,
)