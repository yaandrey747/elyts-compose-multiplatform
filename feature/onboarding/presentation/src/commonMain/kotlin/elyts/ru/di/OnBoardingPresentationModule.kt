package elyts.ru.di

import com.composegears.tiamat.koin.tiamatViewModelOf
import elyts.ru.OnBoardingViewModel
import org.koin.dsl.module

val onBoardingPresentationModule = module {
    tiamatViewModelOf(::OnBoardingViewModel)
}