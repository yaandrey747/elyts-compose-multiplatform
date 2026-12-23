package models

import kotlinx.serialization.Serializable

@Serializable
data class BtnProduct(
    val id: String,
    val title: String,
    val subtitle: String,
    val iconUrl: String,
)