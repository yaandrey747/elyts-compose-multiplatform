package di

import datasource.GetAvailableSizesDataSource
import datasource.GetImageOnModelDataSource
import datasource.GetProductDetailDataSource
import datasource.GetSetDataSource
import datasource.GetTableSizesDataSource
import mappers.BtnMapper
import mappers.DescriptionTabMapper
import mappers.DetaliMapper
import mappers.FashionYearUrlMapper
import mappers.MeasurementMapper
import mappers.MeasurementsMapper
import mappers.OtherColorMapper
import mappers.OtherPhotoMapper
import mappers.ProductDetailMapper
import mappers.table_size.ColumnMapper
import mappers.table_size.ProductSizeUnitMapper
import mappers.table_size.ProductTableSizeMapper
import mappers.table_size.TableColumnMapper
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import repository.ProductRepository
import repository.ProductRepositoryImpl

val productDetailDataModule = module {
    singleOf(::GetAvailableSizesDataSource)
    singleOf(::GetImageOnModelDataSource)
    singleOf(::GetProductDetailDataSource)
    singleOf(::GetSetDataSource)
    singleOf(::GetTableSizesDataSource)

    singleOf(::MeasurementMapper)
    singleOf(::DescriptionTabMapper)
    singleOf(::MeasurementsMapper)
    singleOf(::ProductDetailMapper)
    singleOf(::FashionYearUrlMapper)
    singleOf(::OtherColorMapper)
    singleOf(::DetaliMapper)
    singleOf(::BtnMapper)
    singleOf(::OtherPhotoMapper)
    singleOf(::ColumnMapper)
    singleOf(::ProductSizeUnitMapper)
    singleOf(::ProductTableSizeMapper)
    singleOf(::TableColumnMapper)

    singleOf(::ProductRepositoryImpl) bind ProductRepository::class
}