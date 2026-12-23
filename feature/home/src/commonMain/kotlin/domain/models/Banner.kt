package domain.models

import androidx.compose.runtime.Immutable

@Immutable
data class Banner(
    val id: String,
    val brandId: String?,
    val cat: String?,
    val imageUrl: String,
    val title: String,
    val url: String?,
    var bannerType: BannerType = BannerType.UNKNOWN
)

@Immutable
enum class BannerType {
    UNKNOWN,
    MAIN,
    BRANDS,
    SECONDARY,
    FOR_YOU
}
