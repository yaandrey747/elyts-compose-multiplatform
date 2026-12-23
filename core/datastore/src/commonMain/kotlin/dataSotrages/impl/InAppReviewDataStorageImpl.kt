package dataSotrages.impl

import BaseDataStorage
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import dataSotrages.InAppReviewDataStorage
import utils.DateTimeUtils

internal class InAppReviewDataStorageImpl(
    private val dataStorage: BaseDataStorage
): InAppReviewDataStorage {
    private val prefNameTimeOut = longPreferencesKey("PREF_NAME_IN_APP_REVIEW_TIMEOUT")
    private val prefNameIsNeedShowDialog = booleanPreferencesKey("PREF_NAME_IN_APP_REVIEW_SHOW")

    override suspend fun setTimeOut() {
        if (dataStorage.getBoolean(prefNameIsNeedShowDialog) == false) return
        dataStorage.putLong(DateTimeUtils.getCurrentTime(), prefNameTimeOut)
    }

    override suspend fun isNeedShowDialog(): Boolean {
        val savedTime = dataStorage.getLong(prefNameTimeOut)
        return if (savedTime != null) {
            val currentTimeMillis = DateTimeUtils.getCurrentTime()
            val differenceInMillis = currentTimeMillis - savedTime
            val differenceInDays = (differenceInMillis / (1000 * 60 * 60 * 24)).toInt()
            differenceInDays >= 7
        } else {
            val isNeedShowDialog = dataStorage.getBoolean(prefNameIsNeedShowDialog)
            isNeedShowDialog ?: true
        }
    }

    override suspend fun block() {
        dataStorage.putBoolean(false, prefNameIsNeedShowDialog)
    }
}