package elyts.ru.di

import com.composegears.tiamat.koin.tiamatViewModelOf
import elyts.ru.BrandsViewModel
import org.koin.dsl.module

val brandsPresentationModule = module {
    tiamatViewModelOf(::BrandsViewModel)
}