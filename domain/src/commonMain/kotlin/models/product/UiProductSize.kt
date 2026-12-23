package models.product

import androidx.compose.runtime.Stable

@Stable
data class UiProductSize(
    val id: String,
    val fullName: String,
    val title: SizeTitle,
    val unitSize: UnitSize,
    val subscribe: Boolean,
    val textColor: String,
    val unit: String,
    var isSelected: Boolean = false,
)

fun ProductSize.mapToUi(): UiProductSize {
    val resultTitle = when {
        titleSizeFirst.isBlank() && titleSizeSecond.isNullOrBlank() -> SizeTitle.SingleLine(title)
        titleSizeFirst.isBlank() -> SizeTitle.SingleLine(titleSizeSecond.orEmpty())
        titleSizeSecond.isNullOrBlank() -> SizeTitle.SingleLine(titleSizeFirst)
        else -> SizeTitle.TwoLines(
            top = titleSizeFirst,
            bottom = titleSizeSecond
        )
    }

    val resultUnitSize = when {
        unitFirst.isBlank() -> UnitSize.SingleLine(unitSecond.orEmpty())
        unitSecond.isNullOrBlank() -> UnitSize.SingleLine(unitFirst)
        else -> UnitSize.TwoLines(
            top = unitFirst,
            bottom = unitSecond
        )
    }

    return UiProductSize(
        id = id,
        title = resultTitle,
        subscribe = subscribe,
        fullName = title.ifBlank { text },
        textColor = textColor,
        unit = unit,
        unitSize = resultUnitSize,
        isSelected = isSelected
    )
}

@Stable
sealed interface SizeTitle {
    data class SingleLine(val text: String) : SizeTitle
    data class TwoLines(val top: String, val bottom: String) : SizeTitle {
        override fun toString(): String {
            return "$top / $bottom"
        }
    }
}

@Stable
sealed interface UnitSize {
    data class SingleLine(val text: String) : UnitSize
    data class TwoLines(val top: String, val bottom: String) : UnitSize {
        override fun toString(): String {
            return "$top / $bottom"
        }
    }
}