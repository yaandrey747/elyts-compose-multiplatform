package di

import interactor.WelcomeScreenInteractor
import interactor.impl.WelcomeScreenInteractorImpl
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.bind
import org.koin.dsl.module

val welcomeScreenDomainModule = module {
    factoryOf(::WelcomeScreenInteractorImpl) bind WelcomeScreenInteractor::class
}