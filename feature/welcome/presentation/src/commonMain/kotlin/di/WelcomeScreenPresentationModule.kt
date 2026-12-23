package di

import WelcomeScreenViewModel
import com.composegears.tiamat.koin.tiamatViewModelOf
import org.koin.dsl.module

val welcomeScreenPresentationModule = module {
    tiamatViewModelOf(::WelcomeScreenViewModel)
}