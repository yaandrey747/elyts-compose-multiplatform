package models.ui

import androidx.compose.runtime.Immutable

@Immutable
enum class ProductScreenContentItem(val order: Int) {
    PhotoSlider(0),
    NameInfo(1),
    InReserve(2),
    PriceInfo(3),
    SplitInfo(4),
    OtherColors(5),
    SelectSize(6),
    SelectCity(7),
    Prepayment(8),
    AdditionalInfo(9),
    Buttons(10),
    DetailInfo(11),
    SetList(12),
    ImageOnModel(13),
    AlternativesList(14),
    RelatedList(15),
    WatchRecentlyList(16)
}