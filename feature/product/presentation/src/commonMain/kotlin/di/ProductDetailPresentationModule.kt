package di

import ProductDetailViewModel
import com.composegears.tiamat.koin.tiamatViewModelOf
import interactor.ProductDetailScreenInteractor
import interactor.impl.ProductDetailScreenInteractorImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val productDetailPresentationModule = module {
    // ViewModel

    // Interactor
    singleOf(::ProductDetailScreenInteractorImpl) bind ProductDetailScreenInteractor::class

    tiamatViewModelOf(::ProductDetailViewModel)
    // Mappers
}