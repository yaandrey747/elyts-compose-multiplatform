package usecase

interface SplashInteractor {
    suspend fun categoryIdIsEmpty(): Boolean
    suspend fun selectedCityIsEmpty(): Boolean
    suspend fun initUserUUID()
}