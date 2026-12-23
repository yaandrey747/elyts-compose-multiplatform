package dataSotrages.impl

import BaseDataStorage
import androidx.datastore.preferences.core.stringPreferencesKey
import dataSotrages.PromoCodeDataStorage

internal class PromoCodeDataStorageImpl(
    private val dataStorage: BaseDataStorage
) : PromoCodeDataStorage {

    companion object {
        private val PREF_NAME = stringPreferencesKey("PREF_NAME_PROMO_CODE")
    }

    override suspend fun getPromoCode() = dataStorage.getString(PREF_NAME)

    override suspend fun setPromoCode(promoCode: String?) {
        dataStorage.putString(promoCode.orEmpty(), PREF_NAME)
    }

    override suspend fun removePromoCode() {
        dataStorage.removeKey(PREF_NAME)
    }
}