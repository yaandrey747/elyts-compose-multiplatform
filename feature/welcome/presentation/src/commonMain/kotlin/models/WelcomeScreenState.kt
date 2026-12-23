package models

import androidx.compose.runtime.Stable

@Stable
internal data class WelcomeScreenState(
    val topItem: TabCategoryItem = TabCategoryItem("", ""),
    val bottomItem: TabCategoryItem = TabCategoryItem("", "")
)
