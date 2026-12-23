package mappers

import models.Detali
import models.DetaliDto

internal class DetaliMapper: BaseMapper<DetaliDto, Detali>() {
    override fun map(item: DetaliDto): Detali {
        return Detali(
            item.title.orEmpty(),
            item.value.orEmpty()
        )
    }
}