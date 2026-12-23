package elyts.ru.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import components.extensions.rippleClickable
import models.CityItem
import shared.AppTheme


@Composable
internal fun CityItemView(
    searchQuery: String,
    item: CityItem,
    modifier: Modifier,
    onClick: (item: CityItem) -> Unit,
) {
    Text(
        text = highlightTitleAndRegion(item, searchQuery),
        modifier = modifier
            .height(26.dp)
            .rippleClickable(onClick = { onClick(item) })
            .padding(vertical = 4.dp),
        style = AppTheme.typography.text_14
    )
}

private fun highlightTitleAndRegion(city: CityItem, query: String): AnnotatedString {
    val annotatedString = AnnotatedString.Builder()

    // Обрабатываем title
    val highlightedTitle = highlightText(city.title, query)
    annotatedString.append(highlightedTitle)

    // Добавляем запятую и region без изменений
    if (city.region.isNotBlank()) {
        annotatedString.append(", ${city.region}")
    }

    return annotatedString.toAnnotatedString()
}

// Функция для выделения текста в title
private fun highlightText(text: String, query: String): AnnotatedString {
    val annotatedString = AnnotatedString.Builder()
    val regex = Regex(query, RegexOption.IGNORE_CASE)

    val matches = regex.findAll(text)
    var lastIndex = 0

    matches.forEach { match ->
        annotatedString.append(text.substring(lastIndex, match.range.first))
        annotatedString.pushStyle(SpanStyle(fontWeight = FontWeight.Bold))
        annotatedString.append(match.value)
        annotatedString.pop()
        lastIndex = match.range.last + 1
    }

    if (lastIndex < text.length) {
        annotatedString.append(text.substring(lastIndex))
    }

    return annotatedString.toAnnotatedString()
}