package models

import androidx.compose.runtime.Stable

@Stable
data class TabCategoryItem(
    val id: String,
    val title: String,
    val selected: Boolean = false
)