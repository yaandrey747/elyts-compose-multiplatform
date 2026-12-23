package elyts.ru.di

import com.composegears.tiamat.koin.tiamatViewModel
import com.composegears.tiamat.koin.tiamatViewModelOf
import elyts.ru.SearchCityViewModel
import models.CityItem
import org.koin.dsl.module

val selectCityPresentationModule = module {
    tiamatViewModel { (cityItem: CityItem?)  -> SearchCityViewModel(cityItem, get(), get(), get()) }
}