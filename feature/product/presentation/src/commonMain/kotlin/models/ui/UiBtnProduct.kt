package models.ui

import androidx.compose.runtime.Stable

@Stable
data class UiBtnProduct(
    val id: String,
    val title: String,
    val subtitle: String,
    val iconUrl: String,
    val type: BtnType,
) {
    enum class BtnType {
        Brand, Section, BrandSection
    }
}
