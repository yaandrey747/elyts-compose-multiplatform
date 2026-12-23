package dataSotrages

interface PromoCodeDataStorage {

    suspend fun getPromoCode(): String?
    suspend fun setPromoCode(promoCode: String?)
    suspend fun removePromoCode()
}