package mappers

import models.Measurement
import models.MeasurementsEntity
import models.measurement.MeasurementDto
import models.measurement.MeasurementsDto

internal class MeasurementMapper: BaseMapper<MeasurementDto, Measurement>() {
    override fun map(item: MeasurementDto): Measurement {
        return Measurement(item.title.orEmpty(), item.value.orEmpty())
    }
}

internal class MeasurementsMapper(
    private val measurementMapper: MeasurementMapper
): BaseMapper<MeasurementsDto, MeasurementsEntity>() {
    override fun map(item: MeasurementsDto): MeasurementsEntity {
        return MeasurementsEntity(
            titleBlock = item.titleBlock.orEmpty(),
            elements = item.elements?.map { measurementMapper.map(it) }.orEmpty()
        )
    }
}