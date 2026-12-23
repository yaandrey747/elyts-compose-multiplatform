package mappers

import mappers.product.ProductSizeMapper
import models.Currency
import models.ProductDetail
import models.ProductDetailDto
import utils.orZero

internal class ProductDetailMapper(
    private val productSizeMapper: ProductSizeMapper,
    private val detaliMapper: DetaliMapper,
    private val btnMapper: BtnMapper,
    private val otherPhotoMapper: OtherPhotoMapper,
    private val measurementMapper: MeasurementMapper,
    private val fashionYearUrlMapper: FashionYearUrlMapper,
    private val otherColorMapper: OtherColorMapper,
    private val measurementsMapper: MeasurementsMapper,
    private val descriptionTabMapper: DescriptionTabMapper,
) : BaseMapper<ProductDetailDto, ProductDetail>() {
    override fun map(item: ProductDetailDto) = ProductDetail(
        id = item.id.orEmpty(),
        article = item.article.orEmpty(),
        brand = item.brand.orEmpty(),
        btnBrandSection = item.btnBrandSection?.let { btnMapper.map(it) },
        btnBrand = item.btnBrand?.let { btnMapper.map(it) },
        btnSection = item.btnSection?.let { btnMapper.map(it) },
        cashback = item.cashback.orZero(),
        code = item.code.orEmpty(),
        color = item.color.orEmpty(),
        country = item.country.orEmpty(),
        currency = item.currency ?: Currency.RUB,
        deliveryDescription = item.deliveryDescription.orEmpty(),
        detali = item.detali?.map { detaliMapper.map(it) }.orEmpty(),
        discount = item.discount.orEmpty(),
        discountPrice = item.discountPrice.orZero(),
        fashionYear = item.fashionYear.orEmpty(),
        gender = item.gender.orEmpty(),
        imagesUrls = item.imagesUrls.orEmpty(),
        isAvailableToBuy = item.isAvailableToBuy == true,
        isFavorite = item.isFavorite == true,
        itemDescription = item.itemDescription.orEmpty(),
        material = item.material.orEmpty(),
        model = item.model.orEmpty(),
        obrazNaModeli = item.obrazNaModeli == true,
        oneClickOrderText = item.oneclickOrderText.orEmpty(),
        otherPhoto = item.otherPhoto?.map { otherPhotoMapper.map(it) }.orEmpty(),
        price = item.price.orZero(),
        sizes = item.sizes?.toMutableList()?.map { productSizeMapper.map(it) }
            ?.onEachIndexed { index, productSize ->
                if (index == 0 && item.sizes.size == 1) productSize.isSelected = true
            }
            .orEmpty(),
        structure = item.structure.orEmpty(),
        subscribe = item.subscribe == true,
        text = item.text.orEmpty(),
        textColor = item.textColor.orEmpty(),
        title = item.title.orEmpty(),
        url = item.url.orEmpty(),
        measurements = item.measurements?.map { measurementMapper.map(it) }.orEmpty(),
        measurementsOnModel = item.measurementsOnModel?.let { measurementsMapper.map(it) },
        measurementsCharacteristic = item.measurementsCharacteristics?.let {
            measurementsMapper.map(it)
        },
        measurementsObmer = item.measurementsObmer?.let { measurementsMapper.map(it) },
        deliveryDescriptionTab = item.deliveryDescriptionTab?.let { descriptionTabMapper.map(it) },
        returnDescriptionTab = item.returnDescriptionTab?.let { descriptionTabMapper.map(it) },
        discountByCard = item.discountByCard.orEmpty(),
        exchangeReturnDescription = item.exchangeReturnDescription.orEmpty(),
        fashionYearUrl = item.fashionYearUrl?.let { fashionYearUrlMapper.map(it) },
        informerBestPriceText = item.informerBestPriceText.orEmpty(),
        informerBestPriceTitle = item.informerBestPriceTitle.orEmpty(),
        informerNeedHelp = item.informerNeedHelp.orEmpty(),
        isMarketplace = item.isMarketplace == true,
        linkToWhatsapp = item.linkToWhatsapp.orEmpty(),
        otherColor = item.otherColor?.map { otherColorMapper.map(it) }.orEmpty(),
        prePayment = item.prePayment,
        splitPrice = item.splitPrice,
        productName = item.anonsKeys
    )
}