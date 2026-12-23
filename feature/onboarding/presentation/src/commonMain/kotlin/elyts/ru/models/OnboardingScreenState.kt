package elyts.ru.models

import androidx.compose.runtime.Stable
import models.CityItem

@Stable
internal data class OnboardingScreenState(
    val isOnLocation: Boolean = false,
    val isGranted: Boolean = false,
    val isGettingLocation: Boolean = false,
    val showSelectCityFlow: Boolean = false,
    override val cityItem: CityItem? = null,
    override val cityName: String = "",
): SearchCityStateData
