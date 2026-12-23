package di

import mappers.TabCategoryItemMapper
import mappers.basket.BasketMapper
import mappers.basket.ItemBasketMapper
import mappers.basket.ParamsBasketMapper
import mappers.paging.PaginationDataMapper
import mappers.paging.PaginationMapper
import mappers.paging.PaginationResponseMapper
import mappers.product.CatalogItemListMapper
import mappers.product.CatalogItemMapper
import mappers.product.ProductListMapper
import mappers.product.ProductMapper
import mappers.product.ProductSizeListMapper
import mappers.product.ProductSizeMapper
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val dataMappersModule = module {
    singleOf(::TabCategoryItemMapper)
    singleOf(::ProductSizeMapper)
    singleOf(::ProductMapper)
    singleOf(::ProductListMapper)
    singleOf(::ProductSizeListMapper)
    singleOf(::CatalogItemMapper)
    singleOf(::CatalogItemListMapper)
//    singleOf(OneClickMapper)
//    singleOf(UserMapper)
//    singleOf(ContactUsMapper)

    //Catalog Pagination
    singleOf(::PaginationDataMapper)
    singleOf(::PaginationMapper)
    singleOf(::PaginationResponseMapper)

    //Basket
    singleOf(::BasketMapper)
    singleOf(::ItemBasketMapper)
    singleOf(::ParamsBasketMapper)

    //Filters
//    singleOf(::FilterDetailMapper)
//    singleOf(::FilterItemMapper)
//    singleOf(::FilterSelectParamsMapper)
//    singleOf(::FilterSettingsMapper)
//    singleOf(::FilterSortMapper)
//    singleOf(::FilterValueMapper)
//    singleOf(::FilterBrandsDetailMapper)
//    singleOf(::FilterBrandsValueMapper)

    // Orders
//    singleOf(::OrderCashbackInfoMapper)
//    singleOf(::OrderCityDeliveryMapper)
//    singleOf(::OrderInfoBeforeCreatePaysystemMapper)
//    singleOf(::OrderInfoBeforeCreateDeliveryMapper)
//    singleOf(::OrderInfoBeforeCreateMapper)
//    singleOf(::OrderTypeDeliveryMapper)
//    singleOf(::OrderDeliveryPvzMapper)
//    singleOf(::OrderPaymentTypeItemMapper)
//    singleOf(::OrderParamsMapper)
//    singleOf(::OrderSumInfoMapper)
//    singleOf(::OrderInfoMapper)
//    singleOf(::OrderInfoDeliveryMapper)
//    singleOf(::OrderInfoPaySystemMapper)
//    singleOf(::ProductOrderItemMapper)
//    singleOf(::ProductOrderMapper)
//    singleOf(::OrderPaginationMapper)
//
//    // Profile
//    singleOf(::ProfileUserInfoMapper)
//    singleOf(::ProfileAdvantagesMapper)
//    singleOf(::ProfileBonusMapper)
//    singleOf(::ProfileReferalsMapper)
//
//    singleOf(::SocialItemMapper)
//    singleOf(::PaymentIconMapper)
//
//    singleOf(::SuggestMapper)
//    singleOf(::UrlParseMapper)
//
//    // Blog
//    singleOf(::BlogItemMapper)
//    singleOf(::BlogMainTabMapper)
//    singleOf(::BlogSectionTabMapper)
//    singleOf(::BlogPaginationMapper)
}