package mappers

import models.ProductDetail
import models.product.UnitSize
import models.product.mapToUi
import models.ui.UiBtnProduct
import models.ui.UiProductDetail

fun ProductDetail.mapToIoModel(): UiProductDetail {
    val item = this
    return UiProductDetail(
        id = item.id,
        article = item.article,
        brand = item.brand,
        btnComponents = buildList {
            item.btnBrand?.let {
                add(
                    UiBtnProduct(
                        id = it.id,
                        title = it.title,
                        subtitle = it.subtitle,
                        iconUrl = it.iconUrl,
                        type = UiBtnProduct.BtnType.Brand,
                    )
                )
            }

            item.btnSection?.let {
                add(
                    UiBtnProduct(
                        id = it.id,
                        title = it.title,
                        subtitle = it.subtitle,
                        iconUrl = it.iconUrl,
                        type = UiBtnProduct.BtnType.Section,
                    )
                )
            }

            item.btnBrandSection?.let {
                add(
                    UiBtnProduct(
                        id = it.id,
                        title = it.title,
                        subtitle = it.subtitle,
                        iconUrl = it.iconUrl,
                        type = UiBtnProduct.BtnType.BrandSection,
                    )
                )
            }
        },
        cashback = item.cashback,
        color = item.color,
        code = item.code,
        country = item.country,
        currency = item.currency,
        deliveryDescription = item.deliveryDescription,
        detali = item.detali,
        discountList = item.discount,
        discountPrice = item.discountPrice,
        discountByCard = item.discountByCard,
        exchangeReturnDescription = item.exchangeReturnDescription,
        fashionYear = item.fashionYear,
        fashionYearUrl = item.fashionYearUrl,
        gender = item.gender,
        imagesUrls = item.imagesUrls,
        informerBestPriceText = item.informerBestPriceText,
        informerBestPriceTitle = item.informerBestPriceTitle,
        informerNeedHelp = item.informerNeedHelp,
        isAvailableToBuy = item.isAvailableToBuy,
        isFavorite = item.isFavorite,
        isMarketplace = item.isMarketplace,
        itemDescription = item.itemDescription,
        linkToWhatsapp = item.linkToWhatsapp,
        material = item.material,
        measurements = item.measurements,
        measurementsOnModel = item.measurementsOnModel,
        measurementsCharacteristics = item.measurementsCharacteristic,
        measurementsObmer = item.measurementsObmer,
        deliveryDescriptionTab = item.deliveryDescriptionTab,
        returnDescriptionTab = item.returnDescriptionTab,
        model = item.model,
        productName = item.productName,
        obrazNaModeli = item.obrazNaModeli,
        oneClickOrderText = item.oneClickOrderText,
        otherColor = item.otherColor,
        otherPhoto = item.otherPhoto,
        prePayment = item.prePayment,
        price = item.price,
        sizes = item.sizes.map { it.mapToUi() },
        unitSize = item.sizes.firstOrNull()?.mapToUi()?.unitSize ?: UnitSize.SingleLine(""),
        splitPrice = item.splitPrice,
        structure = item.structure,
        subscribe = item.subscribe,
        text = item.text,
        textColor = item.textColor,
        title = item.title,
        url = item.url
    )
}