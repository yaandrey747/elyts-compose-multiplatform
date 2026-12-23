package utils

import models.Currency
import kotlin.math.ceil
import kotlin.math.floor
import kotlin.math.pow
import kotlin.math.round

/**
 * Форматирует денежную сумму, представленную как Number, с пробелами между разрядами и валютой.
 */

fun Double?.orZero(): Double {
    return this ?: 0.0
}

fun Int?.orZero(): Int {
    return this ?: 0
}

fun Number.formatMoney(
    currency: Currency,
    decimalPlaces: Int = 0,
    decimalSeparator: Char = '.',
    roundingMode: RoundingMode = RoundingMode.HALF_UP,
    forceDecimal: Boolean = false
): String {
    // Конвертируем Number в Double для точных расчетов
    val value = this.toDouble()

    // Округляем согласно правилам
    val roundedValue = when (roundingMode) {
        RoundingMode.UP -> ceil(value * 10.0.pow(decimalPlaces)) / 10.0.pow(decimalPlaces)
        RoundingMode.DOWN -> floor(value * 10.0.pow(decimalPlaces)) / 10.0.pow(decimalPlaces)
        RoundingMode.HALF_UP -> round(value * 10.0.pow(decimalPlaces)) / 10.0.pow(decimalPlaces)
    }

    // Разделяем на целую и дробную части
    val (integerPart, fractionalPart) = roundedValue
        .toString()
        .split('.')
        .let { parts ->
            parts[0] to parts.getOrNull(1).orEmpty()
        }

    // Форматируем целую часть с пробелами
    val formattedInteger = integerPart
        .reversed()
        .chunked(3)
        .joinToString(" ")
        .reversed()

    // Обрабатываем дробную часть
    val formattedFractional = buildString {
        if (decimalPlaces > 0 || forceDecimal) {
            append(decimalSeparator)
            append(
                fractionalPart
                    .padEnd(decimalPlaces, '0')
                    .take(decimalPlaces)
            )
        }
    }

    return "$formattedInteger$formattedFractional ${currency.sign}"
}

enum class RoundingMode { UP, DOWN, HALF_UP }

// Расширения для удобства
fun Number.toMoneyString(
    currency: Currency,
    decimalPlaces: Int = 2
) = this.formatMoney(currency, decimalPlaces)

fun Number.toIntFloor() = floor(this.toDouble()).toInt()

fun Number.getPercentFormatted(maxFractionDigits: Int = 0): String {
    return "- ${this.toInt()}${"%"}"
}


fun Number?.orZero(): Double {
    return (this as? Double) ?: 0.0
}

fun Number?.isZero(): Boolean {
    return this == 0.0
}

fun Number?.isZeroOrNull(): Boolean {
    return this == 0.0 || this == null
}

fun discountListMapToStr(list: List<Double>): List<String> {
    return if (list.size == 1) {
        list.map {
            buildString {
                append("(")
                append(it.getPercentFormatted())
                append(")")
            }
        }
    } else {
        list.map {
            buildString {
                append("(")
                append(it.getPercentFormatted())
                append(")")
            }
        }
    }
}