package models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import models.btn.BtnDto
import models.measurement.MeasurementDto
import models.measurement.MeasurementsDto
import models.response.product.ProductSizeDto

@Serializable
internal data class ProductDetailDto(
    val id: String? = null,
    val article: String? = null,
    val brand: String? = null,
    @SerialName("btn_brand")
    val btnBrand: BtnDto? = null,
    @SerialName("btn_brand_section")
    val btnBrandSection: BtnDto? = null,
    @SerialName("btn_section")
    val btnSection: BtnDto? = null,
    val cashback: Double? = null,
    val code: String? = null,
    val color: String? = null,
    val country: String? = null,
    val currency: Currency? = null,
    @SerialName("delivery_description")
    val deliveryDescription: String? = null,
    val detali: List<DetaliDto>? = null,
    val discount: List<Double>? = null,
    @SerialName("discount_by_card")
    val discountByCard: String? = null,
    @SerialName("discount_price")
    val discountPrice: Double? = null,
    @SerialName("exchange_return_description")
    val exchangeReturnDescription: String? = null,
    @SerialName("fashion_year")
    val fashionYear: String? = null,
    @SerialName("fashion_year_url")
    val fashionYearUrl: FashionYearUrlDto? = null,
    val gender: String? = null,
    @SerialName("images_urls")
    val imagesUrls: List<String>? = null,
    @SerialName("informer_best_price_text")
    val informerBestPriceText: String? = null,
    @SerialName("informer_best_price_title")
    val informerBestPriceTitle: String? = null,
    @SerialName("informer_need_help")
    val informerNeedHelp: String? = null,
    @SerialName("is_available_to_buy")
    val isAvailableToBuy: Boolean? = null,
    @SerialName("is_favorite")
    val isFavorite: Boolean? = null,
    @SerialName("is_marketplace")
    val isMarketplace: Boolean? = null,
    @SerialName("item_description")
    val itemDescription: String? = null,
    @SerialName("link_to_whatsapp")
    val linkToWhatsapp: String? = null,
    val material: String? = null,
    val measurements: List<MeasurementDto>? = null,
    @SerialName("measurements_on_model")
    val measurementsOnModel: MeasurementsDto? = null,
    @SerialName("measurements_characteristics")
    val measurementsCharacteristics: MeasurementsDto? = null,
    @SerialName("measurements_obmer")
    val measurementsObmer: MeasurementsDto? = null,
    @SerialName("delivery_description_tab")
    val deliveryDescriptionTab: DescriptionTabDto? = null,
    @SerialName("return_description_tab")
    val returnDescriptionTab: DescriptionTabDto? = null,
    val model: String? = null,
    @SerialName("anons_keys")
    val anonsKeys: String? = null,
    @SerialName("obraz_na_modeli")
    val obrazNaModeli: Boolean? = null,
    @SerialName("oneclick_order_text")
    val oneclickOrderText: String? = null,
    @SerialName("other_color")
    val otherColor: List<OtherColorDto>? = null,
    @SerialName("other_photo")
    val otherPhoto: List<OtherPhotoDto>? = null,
    @SerialName("pre_payment")
    val prePayment: String? = null,
    val price: Double? = null,
    val sizes: List<ProductSizeDto>? = null,
    @SerialName("split_price")
    val splitPrice: Double? = null,
    val structure: String? = null,
    val subscribe: Boolean? = null,
    val text: String? = null,
    @SerialName("text_color")
    val textColor: String? = null,
    val title: String? = null,
    val url: String? = null,
)