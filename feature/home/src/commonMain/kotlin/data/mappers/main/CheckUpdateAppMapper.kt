package data.mappers.main

import data.models.response.CheckUpdateAppResponse
import domain.models.CheckUpdateApp
import mappers.BaseMapper

class CheckUpdateAppMapper : BaseMapper<CheckUpdateAppResponse?, CheckUpdateApp?>() {
    override fun map(item: CheckUpdateAppResponse?): CheckUpdateApp? {
        return item?.let {
            CheckUpdateApp(
                item.linkApp.orEmpty(),
                item.textUpdate.orEmpty(),
                item.critical ?: false
            )
        }
    }
}