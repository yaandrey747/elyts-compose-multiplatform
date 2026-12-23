package models.ui

import androidx.compose.runtime.Stable
import models.DescriptionTab
import models.Detali
import models.FashionYearUrl
import models.Measurement
import models.MeasurementsEntity
import models.OtherColor
import models.OtherPhoto
import models.mock.MockData
import models.product.Product
import models.product.ProductSize
import models.product.SizeTitle
import models.product.UiProductSize
import models.product.UnitSize

@Stable
data class UiProductDetail(
    val id: String,
    val article: String,
    val brand: String,
    val btnComponents: List<UiBtnProduct>,
    val cashback: Double,
    val color: String,
    val code: String,
    val country: String,
    val currency: models.Currency = models.Currency.RUB,
    val detali: List<Detali>,
    val discountList: List<Double>,
    val discountPrice: Double,
    val discountByCard: String,
    val exchangeReturnDescription: String,
    val fashionYear: String,
    val fashionYearUrl: FashionYearUrl?,
    val gender: String,
    val imagesUrls: List<String>,
    val informerBestPriceText: String,
    val informerBestPriceTitle: String,
    val informerNeedHelp: String,
    val isAvailableToBuy: Boolean,
    var isFavorite: Boolean,
    val isMarketplace: Boolean,
    val itemDescription: String,
    val linkToWhatsapp: String,
    val material: String,
    val measurements: List<Measurement>,
    val measurementsOnModel: MeasurementsEntity?,
    val measurementsCharacteristics: MeasurementsEntity?,
    val measurementsObmer: MeasurementsEntity?,
    val deliveryDescription: String,
    val deliveryDescriptionTab: DescriptionTab?,
    val returnDescriptionTab: DescriptionTab?,
    val model: String,
    val productName: String?,
    val obrazNaModeli: Boolean,
    val oneClickOrderText: String,
    val otherColor: List<OtherColor>,
    val otherPhoto: List<OtherPhoto>,
    val prePayment: String?,
    val price: Double,
    val sizes: List<UiProductSize>?,
    val unitSize: UnitSize,
    val splitPrice: Double?,
    val structure: String,
    val subscribe: Boolean,
    val text: String,
    val textColor: String,
    val title: String,
    val url: String,
) {
    companion object {
        val Empty = UiProductDetail(
            id = "",
            article = "",
            brand = "",
            btnComponents = listOf(),
            cashback = 0.0,
            color = "",
            code = "",
            country = "",
            currency = models.Currency.RUB,
            deliveryDescription = "",
            detali = listOf(),
            discountList = listOf(),
            discountPrice = 0.0,
            discountByCard = "",
            exchangeReturnDescription = "",
            fashionYear = "",
            fashionYearUrl = null,
            gender = "",
            imagesUrls = listOf(),
            informerBestPriceText = "",
            informerBestPriceTitle = "",
            informerNeedHelp = "",
            isAvailableToBuy = false,
            isFavorite = false,
            isMarketplace = false,
            itemDescription = "",
            linkToWhatsapp = "",
            material = "",
            measurements = listOf(),
            measurementsCharacteristics = null,
            measurementsOnModel = null,
            measurementsObmer = null,
            deliveryDescriptionTab = null,
            returnDescriptionTab = null,
            model = "",
            productName = "",
            obrazNaModeli = false,
            oneClickOrderText = "",
            otherColor = listOf(),
            otherPhoto = listOf(),
            prePayment = null,
            price = 0.0,
            sizes = listOf(),
            unitSize = MockData.sizesSingleLine.first().unitSize,
            splitPrice = null,
            structure = "",
            subscribe = false,
            text = "",
            textColor = "",
            title = "",
            url = ""
        )
    }

    fun generateProduct() = Product(
        id = id,
        title = title,
        cashback = cashback,
        code = code,
        currency = currency,
        discount = discountList,
        discountPrice = discountPrice,
        fashionYear = fashionYear,
        imageUrl = imagesUrls.firstOrNull().orEmpty(),
        imagesUrls = imagesUrls,
        isAvailableToBuy = isAvailableToBuy,
        isFavorite = isFavorite,
        model = model,
        price = price,
        sizes = sizes?.map {
            ProductSize(
                id = it.id,
                title = text,
                titleSizeFirst = when (val value = it.title) {
                    is SizeTitle.SingleLine -> value.text
                    is SizeTitle.TwoLines -> value.top
                },
                titleSizeSecond = when (val value = it.title) {
                    is SizeTitle.SingleLine -> null
                    is SizeTitle.TwoLines -> value.bottom
                },
                unitFirst = when (val value = it.unitSize) {
                    is UnitSize.SingleLine -> value.text
                    is UnitSize.TwoLines -> value.top
                },
                unitSecond = when (val value = it.unitSize) {
                    is UnitSize.SingleLine -> null
                    is UnitSize.TwoLines -> value.bottom
                },
                subscribe = it.subscribe,
                text = it.fullName,
                textColor = it.textColor,
                unit = it.unit,
                isSelected = it.isSelected
            )
        }
    )
}
