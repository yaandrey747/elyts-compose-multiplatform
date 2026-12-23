package models

import kotlinx.serialization.Serializable

@Serializable
data class DetaliParamsData(
    val detali: List<Detali>?,
    val measurements: List<Measurement>?
)
