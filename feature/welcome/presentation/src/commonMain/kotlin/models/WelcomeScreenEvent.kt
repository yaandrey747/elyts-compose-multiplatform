package models

import androidx.compose.runtime.Immutable

@Immutable
internal sealed interface WelcomeScreenEvent {
    data class CategoryClick(val item: TabCategoryItem) : WelcomeScreenEvent
}