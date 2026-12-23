package di

import SplashScreenViewModel
import com.composegears.tiamat.koin.tiamatViewModel
import org.koin.dsl.module

val splashPresentationModule = module {
    tiamatViewModel { SplashScreenViewModel(get()) }
}