package elyts.ru.models

import org.jetbrains.compose.resources.StringResource
import utils.BindToType

sealed interface BrandUI {
    data class Title(
        @BindToType(StringResource::class)
        val textRes: StringResource
    ) : BrandUI

    data class BrandImage(
        val id: String,
        val title: String,
        val imageUrl: String?,
        var isFavorite: Boolean
    ) : BrandUI

    data class Letter(val name: String) : BrandUI
    data class BrandItem(
        val id: String,
        val title: String,
        var isFavorite: Boolean
    ) : BrandUI
}

fun BrandUI.id(): String {
    return when (this) {
        is BrandUI.BrandImage -> id
        is BrandUI.BrandItem -> id
        else -> ""
    }
}

fun BrandUI.title(): String {
    return when (this) {
        is BrandUI.BrandImage -> title
        is BrandUI.BrandItem -> title
        else -> ""
    }
}

fun BrandUI.isFavorite(): Boolean {
    return when (this) {
        is BrandUI.BrandImage -> isFavorite
        is BrandUI.BrandItem -> isFavorite
        else -> false
    }
}