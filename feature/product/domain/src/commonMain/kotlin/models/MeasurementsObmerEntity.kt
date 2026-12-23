package models

import kotlinx.serialization.Serializable

@Serializable
data class MeasurementsObmerEntity(
    val titleBlock: String,
    val elements: List<Measurement>
)
