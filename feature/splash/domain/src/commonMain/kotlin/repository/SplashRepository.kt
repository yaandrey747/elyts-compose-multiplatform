package repository

import models.CityItem

interface SplashRepository {
    suspend fun getCategoryId(): String?
    suspend fun getSelectedCity(): CityItem?
    suspend fun getUserUUID()
}