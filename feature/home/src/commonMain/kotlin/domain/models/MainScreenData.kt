package domain.models

import models.product.Product

data class MainScreenData(
    val main: List<Banner>,
    val elytsStyle: List<Product>,
    val elytsStyleId: String,
    val newBrands: List<Banner>,
    val forYou: List<Banner>,
    val secondary: List<Banner>
)