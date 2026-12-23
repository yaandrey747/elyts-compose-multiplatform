package repository

import BaseResponse
import dataSotrages.CategoryDataStorage
import datasource.GetAvailableSizesDataSource
import datasource.GetImageOnModelDataSource
import datasource.GetProductDetailDataSource
import datasource.GetSetDataSource
import datasource.GetTableSizesDataSource
import mappers.Mappers
import mappers.ProductDetailMapper
import mappers.product.ProductListMapper
import mappers.product.ProductSizeListMapper
import mappers.table_size.ProductTableSizeMapper
import models.ProductDetail
import models.product.Product
import models.product.ProductSize
import models.table_size.ProductTableSize

internal class ProductRepositoryImpl(
    private val getAvailableSizesDataSource: GetAvailableSizesDataSource,
    private val getImageOnModelDataSource: GetImageOnModelDataSource,
    private val getProductDetailDataSource: GetProductDetailDataSource,
    private val getSetDataSource: GetSetDataSource,
    private val getTableSizesDataSource: GetTableSizesDataSource,
    private val productDetailMapper: ProductDetailMapper,
    private val productListMapper: ProductListMapper,
    private val productSizeListMapper: ProductSizeListMapper,
    private val tableSizeMapper: ProductTableSizeMapper,
    private val categoryDataStorage: CategoryDataStorage
) : ProductRepository, Mappers {

    override suspend fun getDetailProduct(
        productId: String,
        recommendationBlockName: String?
    ): BaseResponse<ProductDetail> {
        return getProductDetailDataSource.get(productId, recommendationBlockName).run {
            mapResponse(this, productDetailMapper)
        }
    }

    override suspend fun getImageModel(productId: String): BaseResponse<List<Product>> {
        return getImageOnModelDataSource.get(productId).run {
            mapResponse(this, productListMapper)
        }
    }

    override suspend fun getAvailableSizes(productId: String): BaseResponse<List<ProductSize>> {
        return getAvailableSizesDataSource.get(productId).run {
            mapResponse(this, productSizeListMapper)
        }
    }

    override suspend fun getTableSize(productId: String): BaseResponse<ProductTableSize> {
        return getTableSizesDataSource.get(productId).run {
            mapResponse(this, tableSizeMapper)
        }
    }

    override suspend fun getSetForProduct(productId: String): BaseResponse<List<Product>> {
        return getSetDataSource.get(productId).run {
            mapResponse(this, productListMapper)
        }
    }

    override suspend fun getCategoryId(): String? {
        return categoryDataStorage.getCategoryId()
    }
}