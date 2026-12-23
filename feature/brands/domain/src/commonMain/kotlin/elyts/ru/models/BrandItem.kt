package elyts.ru.models

interface Brand {
    val id: String
    val title: String
    val imageUrl: String?
    var isFavorite: Boolean
}

data class BrandItem(
    val letter: String,
    val elements: List<BrandElement>
)

data class BrandLetter(
    val letter: String
)

data class BrandElement(
    override val id: String,
    override val title: String,
    override val imageUrl: String?,
    override var isFavorite: Boolean = false
) : Brand
