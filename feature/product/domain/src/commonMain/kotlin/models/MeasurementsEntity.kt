package models

import kotlinx.serialization.Serializable

@Serializable
data class MeasurementsEntity(
    val titleBlock: String,
    val elements: List<Measurement>
)
