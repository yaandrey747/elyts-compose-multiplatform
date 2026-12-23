package usecase.impl

import repository.SplashRepository
import usecase.SplashInteractor

internal class SplashInteractorImpl(
    private val repository: SplashRepository
) : SplashInteractor {

    override suspend fun categoryIdIsEmpty(): Boolean {
        return repository.getCategoryId().isNullOrBlank()
    }

    override suspend fun selectedCityIsEmpty(): Boolean {
        return repository.getSelectedCity() == null
    }

    override suspend fun initUserUUID() {
        repository.getUserUUID()
    }
}