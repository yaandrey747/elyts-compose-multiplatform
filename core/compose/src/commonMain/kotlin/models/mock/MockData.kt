package models.mock

import coil3.ComponentRegistry
import coil3.ImageLoader
import coil3.disk.DiskCache
import coil3.memory.MemoryCache
import coil3.request.Disposable
import coil3.request.ImageRequest
import coil3.request.ImageResult
import models.Currency
import models.product.Product
import models.product.SizeTitle
import models.product.UiProductSize
import models.product.UnitSize
import utils.formatMoney
import utils.getPercentFormatted

object MockData {
    val imageLoader: ImageLoader by lazy {
        object : ImageLoader {
            override val components: ComponentRegistry = ComponentRegistry()
            override val defaults: ImageRequest.Defaults
                get() = TODO("Not yet implemented")
            override val diskCache: DiskCache? = null
            override val memoryCache: MemoryCache? = null
            override fun enqueue(request: ImageRequest): Disposable {
                TODO("Not yet implemented")
            }

            override suspend fun execute(request: ImageRequest): ImageResult {
                TODO("Not yet implemented")
            }

            override fun newBuilder(): ImageLoader.Builder {
                TODO("Not yet implemented")
            }

            override fun shutdown() {
                TODO("Not yet implemented")
            }

        }
    }

    fun price(): String = (0..200000).random().formatMoney(Currency.RUB)

    fun discount(): String = (10..100).random().getPercentFormatted()

    val sizesTwoLines: List<UiProductSize> by lazy {
        buildList {
            var firstSize = 36
            var secondSize = 4
            repeat(6) {
                firstSize += 2
                secondSize += 2

                add(
                    UiProductSize(
                        id = "",
                        title = SizeTitle.SingleLine(size.toString()),
                        subscribe = (0..10).random() == 4,
                        fullName = "",
                        textColor = "",
                        unit = "",
                        unitSize = UnitSize.SingleLine("RU"),
                        isSelected = (0..10).random() == 5
                    )
                )
            }
        }
    }

    val sizesSingleLine: List<UiProductSize> by lazy {
        buildList {
            var size = 36
            repeat(6) {
                size += 2

                add(
                    UiProductSize(
                        id = "",
                        title = SizeTitle.SingleLine(size.toString()),
                        subscribe = (0..10).random() == 4,
                        fullName = "",
                        textColor = "",
                        unit = "",
                        unitSize = UnitSize.SingleLine("RU"),
                        isSelected = (0..10).random() == 5
                    )
                )
            }
        }
    }

    val listProducts: List<Product> by lazy {
        List(10) {
            Product(
                id = "$it",
                title = "Disel пизель дизель",
                cashback = 100.0,
                code = "Nicklas",
                currency = Currency.RUB,
                discount = listOf(),
                discountPrice = 0.0,
                fashionYear = "Весна-лето 2024",
                imageUrl = "Kristyna",
                imagesUrls = listOf(),
                isAvailableToBuy = true,
                isFavorite = true,
                model = "Одежда которую вы заслужили, но не будем никогда носить",
                price = 2000.0,
                sizes = listOf(),
                isDiscount = false
            )
        }
    }
}