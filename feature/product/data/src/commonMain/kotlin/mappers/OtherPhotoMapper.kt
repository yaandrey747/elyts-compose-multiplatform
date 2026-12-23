package mappers

import models.OtherPhoto
import models.OtherPhotoDto

internal class OtherPhotoMapper: BaseMapper<OtherPhotoDto, OtherPhoto>() {
    override fun map(item: OtherPhotoDto): OtherPhoto {
        return OtherPhoto(
            item.id.orEmpty(),
            item.imageUrl.orEmpty()
        )
    }
}