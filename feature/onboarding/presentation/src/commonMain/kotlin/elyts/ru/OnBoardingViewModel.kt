package elyts.ru

import components.base.BaseViewModel
import dataSotrages.SelectedCityDataStorage
import dev.icerock.moko.permissions.PermissionsController
import elyts.ru.models.LocationData
import elyts.ru.models.OnboardingScreenAction
import elyts.ru.models.OnboardingScreenEvent
import elyts.ru.models.OnboardingScreenState
import elyts.ru.usecase.GetCityListUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import models.CityItem

internal class OnBoardingViewModel(
    val permissionsController: PermissionsController,
    private val getCityListUseCase: GetCityListUseCase,
    private val cityItemDataStorage: SelectedCityDataStorage,
) : BaseViewModel<OnboardingScreenState, OnboardingScreenAction, OnboardingScreenEvent>(
    defaultState = OnboardingScreenState(),
) {
    override fun obtainEvent(viewEvent: OnboardingScreenEvent) {
        when (viewEvent) {
            OnboardingScreenEvent.OffGeoLocation -> {
                handleCancelGeoLocation()
            }

            OnboardingScreenEvent.OnGeoLocation -> {
                updateState { copy(isOnLocation = true) }
            }

            OnboardingScreenEvent.DeniedLocation -> {
                navigateToMainScreen()
            }

            is OnboardingScreenEvent.SaveLocation -> saveLocation(
                location = viewEvent.location
            )

            OnboardingScreenEvent.NavigateToMainScreen -> navigateToMainScreen()

            OnboardingScreenEvent.CloseFlow -> handleCancelGeoLocation()

            OnboardingScreenEvent.GrantedLocation -> updateState {
                copy(isGranted = true)
            }

            is OnboardingScreenEvent.SaveCity -> saveCity(viewEvent.city)
        }
    }

    private fun handleCancelGeoLocation() {
        viewModelScope.launch {
            withContext(Dispatchers.IO) { cityItemDataStorage.saveCity(CityItem.MoscowCity) }

            navigateToMainScreen()
        }
    }

    private fun navigateToMainScreen() {
        sendAction { OnboardingScreenAction.NavigateToMain }
    }

    private fun saveLocation(location: LocationData?) {
        if (location == null) {
            updateState {
                copy(
                    showSelectCityFlow = true,
                    cityItem = CityItem.MoscowCity
                )
            }
        } else {
            updateState { copy(isGettingLocation = true) }
            updateState { copy(cityName = location.cityName.orEmpty()) }

            if (location.cityName.isNullOrBlank()) {
                updateState {
                    copy(
                        showSelectCityFlow = true,
                        cityItem = CityItem.MoscowCity
                    )
                }
            } else {
                loadCity(location.cityName.orEmpty())
            }
        }
    }

    private fun saveCity(cityName: String?) {
        if (cityName.isNullOrBlank()) {
            updateState {
                copy(
                    showSelectCityFlow = true,
                    cityItem = CityItem.MoscowCity
                )
            }
        } else {
            updateState { copy(isGettingLocation = true) }
            updateState { copy(cityName = cityName) }

            if (cityName.isBlank()) {
                updateState {
                    copy(
                        showSelectCityFlow = true,
                        cityItem = CityItem.MoscowCity
                    )
                }
            } else {
                loadCity(cityName)
            }
        }
    }

    private fun loadCity(cityName: String) {
        runMethod(
            method = { getCityListUseCase.getCity(cityName) },
            onSuccess = { listCity ->
                updateState {
                    copy(
                        cityItem = listCity.firstOrNull() ?: CityItem.MoscowCity,
                        showSelectCityFlow = true
                    )
                }
            }
        )
    }
}