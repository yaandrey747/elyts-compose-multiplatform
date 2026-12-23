import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.Badge
import components.BadgeClicked
import components.BtnComponentView
import components.EmptyProductNotice
import components.FountInCheaperInfoView
import components.OtherColorView
import components.PhotoSliderView
import components.PriceView
import components.ProductInformationView
import components.ReserveView
import components.SplitPriceView
import components.bottomSheet.ProductSelectSizeBottomSheet
import components.bottomSheet.SplitModalBottomSheet
import components.bottomSheet.SuccessAddToBasketBottomSheet
import components.components.DotSize
import components.components.ElytsSnackBar
import components.components.ElytsToolbar
import components.components.LoadingView
import components.components.ProductCard
import components.components.RecommendationView
import components.components.SelectSizeView
import components.components.VSpacer
import components.components.bottom_sheets.SubscribeProductBottomSheet
import components.components.bottom_sheets.SuccessSubscribeProductBottomSheet
import components.components.buttons.ElytsBackIconButton
import components.components.buttons.ElytsFilledButton
import components.components.buttons.ElytsTextButton
import components.productInfoView.ProductInfoView
import elyts.core.common.generated.resources.ic_arrow_right
import elyts.core.common.generated.resources.ic_heart
import elyts.core.common.generated.resources.ic_heart_filled_l
import elyts.core.common.generated.resources.ic_notification_on
import elyts.core.common.generated.resources.ic_share_android
import elyts.core.common.generated.resources.product_screen_add_product_to_basket
import elyts.core.common.generated.resources.product_screen_alternatives_products
import elyts.core.common.generated.resources.product_screen_buy_one_click
import elyts.core.common.generated.resources.product_screen_copy_code
import elyts.core.common.generated.resources.product_screen_image_on_model
import elyts.core.common.generated.resources.product_screen_previously_viewed
import elyts.core.common.generated.resources.product_screen_product_in_basket
import elyts.core.common.generated.resources.product_screen_related_products
import elyts.core.common.generated.resources.product_screen_set_title
import elyts.feature.product.presentation.generated.resources.Res
import elyts.feature.product.presentation.generated.resources.subscribe_to_notice
import models.ProductScreenEvent
import models.ProductScreenState
import models.ProductViewType
import models.ui.ProductScreenContentItem
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import shared.AppTheme
import shared.sharedContent.ShareLink
import utils.discountListMapToStr
import utils.formatMoney
import elyts.core.common.generated.resources.Res as ResCommon

private val padding16 = 16.dp

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
internal fun ProductScreenContent(
    state: ProductScreenState,
    scrollState: LazyListState,
    eventHandler: (event: ProductScreenEvent) -> Unit
) {
    val brandToolbarTitleVisible by remember {
        derivedStateOf {
            (scrollState.layoutInfo.visibleItemsInfo.firstOrNull()?.index ?: 0) > 1
        }
    }
    val price = remember(state.product.price, state.product.discountPrice) {
        if (state.product.discountList.isEmpty()) {
            state.product.price.formatMoney(state.product.currency)
        } else {
            state.product.discountPrice.formatMoney(state.product.currency)
        }
    }

    var expandedProductInfoView by remember { mutableStateOf(false) }

    val isSharedProduct = remember { mutableStateOf(false) }

    if (isSharedProduct.value) {
        ShareLink(
            title = state.product.title,
            subtitle = state.product.productName?.ifBlank { state.product.model },
            imageUrl = state.product.imagesUrls.firstOrNull(),
            url = state.product.url
        )

        isSharedProduct.value = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            ElytsToolbar(
                title = if (brandToolbarTitleVisible) state.product.brand else "",
                subtitle = if (brandToolbarTitleVisible) price else "",
                modifier = Modifier.fillMaxWidth(),
                navigationIcon = {
                    ElytsBackIconButton { eventHandler(ProductScreenEvent.OnBackClick) }
                },
                rightIcons = {
                    IconButton(onClick = {
                        isSharedProduct.value = true
                        eventHandler(ProductScreenEvent.ShareClick)
                    }) {
                        Icon(
                            painter = painterResource(ResCommon.drawable.ic_share_android),
                            contentDescription = null
                        )
                    }

                    IconButton(onClick = { eventHandler(ProductScreenEvent.MainFavoriteClick) }) {
                        Icon(
                            painter = painterResource(
                                if (state.product.isFavorite) {
                                    ResCommon.drawable.ic_heart_filled_l
                                } else {
                                    ResCommon.drawable.ic_heart
                                }
                            ),
                            tint = if (state.product.isFavorite) {
                                AppTheme.colors.primary500
                            } else {
                                AppTheme.colors.neutral500
                            },
                            contentDescription = null
                        )
                    }
                }
            )

            LazyColumn(
                modifier = Modifier
                    .weight(1f),
                state = scrollState,
                contentPadding = PaddingValues(bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(28.dp),
            ) {
                items(
                    items = state.contentItems,
                    contentType = { it }
                ) { type ->
                    when (type) {
                        ProductScreenContentItem.PhotoSlider -> {
                            Column {
                                PhotoSliderView(
                                    items = state.product.imagesUrls,
                                    modifier = Modifier.fillMaxWidth(),
                                    imageOnModel = state.imageOnTheModel.isNotEmpty(),
                                    eventHandler = eventHandler
                                )

                                VSpacer(20)

                                when {
                                    state.product.fashionYear.isBlank()
                                            && state.product.fashionYearUrl?.value.isNullOrBlank() -> Unit

                                    state.product.fashionYearUrl?.value.isNullOrBlank() ->
                                        Badge(title = state.product.fashionYear)

                                    state.product.fashionYear.isNotBlank() ->
                                        BadgeClicked(title = state.product.fashionYear) {
                                            eventHandler(ProductScreenEvent.BadgeClick)
                                        }
                                }
                            }
                        }

                        ProductScreenContentItem.NameInfo -> {
                            ProductInformationView(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = padding16),
                                brandName = state.product.brand,
                                model = if (state.product.productName.isNullOrBlank()) {
                                    state.product.model
                                } else {
                                    state.product.productName
                                },
                                code = state.product.code
                            ) {
                                eventHandler(ProductScreenEvent.CopyCodeClick)
                            }
                        }

                        ProductScreenContentItem.InReserve -> {
                            ReserveView(modifier = Modifier.padding(padding16))
                        }

                        ProductScreenContentItem.PriceInfo -> {
                            PriceView(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = padding16),
                                isDiscount = state.product.discountList.isNotEmpty(),
                                price = state.product.price.formatMoney(state.product.currency),
                                discountPrice = state.product.discountPrice.formatMoney(state.product.currency),
                                discountList = discountListMapToStr(state.product.discountList),
                                cashback = state.product.cashback.formatMoney(state.product.currency),
                                discountText = state.product.discountByCard
                            )
                        }

                        ProductScreenContentItem.SplitInfo -> {
                            SplitPriceView(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = padding16),
                                price = state.product.splitPrice?.formatMoney(state.product.currency)
                                    .orEmpty()
                            ) {
                                eventHandler(ProductScreenEvent.SplitInfoClick)
                            }
                        }

                        ProductScreenContentItem.OtherColors -> {
                            OtherColorView(
                                modifier = Modifier.fillMaxWidth(),
                                color = state.product.color,
                                items = state.product.otherColor,
                            ) {
                                eventHandler(ProductScreenEvent.OtherColorClick(it))
                            }
                        }

                        ProductScreenContentItem.SelectSize -> {
                            SelectSizeView(
                                unitSize = state.product.unitSize,
                                productSizeItems = state.product.sizes.orEmpty(),
                                onClickSize = {
                                    eventHandler(ProductScreenEvent.SelectSizeClick(it))
                                },
                                onClickTableSizes = {
                                    eventHandler(ProductScreenEvent.TableSizesClick)
                                }
                            )
                        }

                        ProductScreenContentItem.SelectCity -> {
                            // TODO
                        }

                        ProductScreenContentItem.Prepayment -> {
                            Text(
                                text = state.product.prePayment.orEmpty(),
                                modifier = Modifier.padding(padding16),
                                color = AppTheme.colors.neutral300,
                                style = AppTheme.typography.text_12
                            )
                        }

                        ProductScreenContentItem.AdditionalInfo -> {
                            FountInCheaperInfoView(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = padding16)
                            ) {
                                eventHandler(ProductScreenEvent.WhatsUpClick)
                            }
                        }

                        ProductScreenContentItem.Buttons -> {
                            LazyRow(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                contentPadding = PaddingValues(horizontal = padding16),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(state.product.btnComponents) { item ->
                                    BtnComponentView(item) {
                                        eventHandler(ProductScreenEvent.ComponentButtonClick(it))
                                    }
                                }
                            }
                        }

                        ProductScreenContentItem.DetailInfo -> {
                            ProductInfoView(
                                expand = expandedProductInfoView,
                                onExpand = {
                                    expandedProductInfoView = !expandedProductInfoView
                                },
                                state = state,
                                eventHandler = eventHandler
                            )
                        }

                        ProductScreenContentItem.SetList -> {
                            RecommendationView(
                                title = stringResource(ResCommon.string.product_screen_set_title),
                                products = state.setList.chunked(2),
                                dotSize = DotSize.Small,
                                onProductClick = {
                                    eventHandler(
                                        ProductScreenEvent.ProductClick(
                                            product = it,
                                            recommBlockType = ProductViewType.SET
                                        )
                                    )
                                },
                                onFavoriteProductClick = {
                                    eventHandler(
                                        ProductScreenEvent.FavoriteClick(
                                            product = it,
                                            recommBlockType = ProductViewType.SET
                                        )
                                    )
                                },
                            )
                        }

                        ProductScreenContentItem.ImageOnModel -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = padding16),
                            ) {
                                Text(
                                    text = stringResource(ResCommon.string.product_screen_image_on_model),
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    color = AppTheme.colors.neutral500,
                                    style = AppTheme.typography.h3
                                )

                                VSpacer(height = 16)

                                FlowRow(
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalArrangement = Arrangement.spacedBy(24.dp)
                                ) {
                                    state.imageOnTheModel.forEach { product ->
                                        ProductCard(
                                            data = product,
                                            onFavoriteClick = {
                                                eventHandler(
                                                    ProductScreenEvent.FavoriteClick(
                                                        product = it,
                                                        recommBlockType = ProductViewType.IMAGE_MODEL
                                                    )
                                                )
                                            },
                                            onCardClick = {
                                                eventHandler(
                                                    ProductScreenEvent.ProductClick(
                                                        product = it,
                                                        recommBlockType = ProductViewType.IMAGE_MODEL
                                                    )
                                                )
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        ProductScreenContentItem.AlternativesList -> {
                            RecommendationView(
                                title = stringResource(ResCommon.string.product_screen_alternatives_products),
                                products = state.alternativesProducts.chunked(2),
                                dotSize = DotSize.Small,
                                onProductClick = {
                                    eventHandler(
                                        ProductScreenEvent.ProductClick(
                                            product = it,
                                            recommBlockType = ProductViewType.ALTERNATIVES_RECOMMENDED
                                        )
                                    )
                                },
                                onFavoriteProductClick = {
                                    eventHandler(
                                        ProductScreenEvent.FavoriteClick(
                                            product = it,
                                            recommBlockType = ProductViewType.ALTERNATIVES_RECOMMENDED
                                        )
                                    )
                                },
                            )
                        }

                        ProductScreenContentItem.RelatedList -> {
                            RecommendationView(
                                title = stringResource(ResCommon.string.product_screen_related_products),
                                products = state.relatedProducts.chunked(2),
                                dotSize = DotSize.Small,
                                onProductClick = {
                                    eventHandler(
                                        ProductScreenEvent.ProductClick(
                                            product = it,
                                            recommBlockType = ProductViewType.RELATED_RECOMMENDED
                                        )
                                    )
                                },
                                onFavoriteProductClick = {
                                    eventHandler(
                                        ProductScreenEvent.FavoriteClick(
                                            product = it,
                                            recommBlockType = ProductViewType.RELATED_RECOMMENDED
                                        )
                                    )
                                },
                            )
                        }

                        ProductScreenContentItem.WatchRecentlyList -> {
                            RecommendationView(
                                title = stringResource(ResCommon.string.product_screen_previously_viewed),
                                products = state.watchRecentlyProducts.chunked(2),
                                dotSize = DotSize.Small,
                                onProductClick = {
                                    eventHandler(
                                        ProductScreenEvent.ProductClick(
                                            product = it,
                                            recommBlockType = ProductViewType.VIEWED_RECOMMENDED
                                        )
                                    )
                                },
                                onFavoriteProductClick = {
                                    eventHandler(
                                        ProductScreenEvent.FavoriteClick(
                                            product = it,
                                            recommBlockType = ProductViewType.VIEWED_RECOMMENDED
                                        )
                                    )
                                },
                            )
                        }
                    }
                }
            }
        }

        Column(
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            ElytsSnackBar(
                state.isCopyCode,
                modifier = Modifier,
                text = stringResource(ResCommon.string.product_screen_copy_code)
            )

            AnimatedContent(
                targetState = state.productStatus,
                transitionSpec = {
                    slideInVertically { height -> height } togetherWith
                            slideOutVertically { height -> -height }
                }
            ) { targetState ->
                when (targetState) {
                    ProductScreenState.ProductStatus.Default -> {
                        Row(
                            modifier = Modifier
                                .background(color = AppTheme.colors.neutral)
                                .fillMaxWidth()
                                .padding(horizontal = padding16)
                                .padding(top = 8.dp, bottom = 12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ElytsTextButton(
                                text = stringResource(ResCommon.string.product_screen_buy_one_click),
                                modifier = Modifier
                                    .height(48.dp)
                                    .weight(1f)
                            ) {
                                eventHandler(ProductScreenEvent.BuyInOneClick)
                            }

                            ElytsFilledButton(
                                text = stringResource(ResCommon.string.product_screen_add_product_to_basket),
                                modifier = Modifier.weight(1f)
                            ) {
                                eventHandler(ProductScreenEvent.AddToBasketClick)
                            }
                        }
                    }

                    ProductScreenState.ProductStatus.NotAvailableToBuy -> {
                        EmptyProductNotice()
                    }

                    ProductScreenState.ProductStatus.SubscribeProduct -> {
                        Box(
                            modifier = Modifier
                                .background(color = AppTheme.colors.neutral)
                                .fillMaxWidth()
                                .padding(horizontal = padding16)
                                .padding(top = 8.dp, bottom = 12.dp)
                        ) {
                            ElytsTextButton(
                                text = stringResource(Res.string.subscribe_to_notice),
                                modifier = Modifier
                                    .fillMaxWidth(),
                                startIcon = {
                                    Icon(
                                        painter = painterResource(ResCommon.drawable.ic_notification_on),
                                        contentDescription = null,
                                        tint = AppTheme.colors.neutral500
                                    )
                                }
                            ) {
                                eventHandler(ProductScreenEvent.SubscribeOnNotice)
                            }
                        }
                    }

                    ProductScreenState.ProductStatus.ProductInBasket -> {
                        Box(
                            modifier = Modifier
                                .background(color = AppTheme.colors.neutral)
                                .fillMaxWidth()
                                .padding(horizontal = padding16)
                                .padding(top = 8.dp, bottom = 12.dp)
                        ) {
                            ElytsFilledButton(
                                text = stringResource(ResCommon.string.product_screen_product_in_basket),
                                modifier = Modifier.fillMaxWidth(),
                                endIcon = {
                                    Icon(
                                        painter = painterResource(ResCommon.drawable.ic_arrow_right),
                                        contentDescription = null,
                                        tint = it
                                    )
                                }
                            ) {
                                eventHandler(ProductScreenEvent.NavigateToBasket)
                            }
                        }
                    }
                }
            }
        }

        LoadingView(state.isLoading)
    }

    if (state.isShowSelectSizeDialog) {
        ProductSelectSizeBottomSheet(
            sheetState = rememberModalBottomSheetState(),
            onDismiss = { eventHandler(ProductScreenEvent.DismissSelectSizeDialog) },
            productStatus = state.productStatus,
            isVisibleButtonToBasket = !state.toBuyInOneClickActive,
            selectSize = state.selectedSize,
            sizes = state.product.sizes.orEmpty(),
            eventHandler = eventHandler
        )
    }

    if (state.isShowSplitInfoDialog) {
        SplitModalBottomSheet(
            sheetState = rememberModalBottomSheetState(),
            onDismissRequest = { eventHandler(ProductScreenEvent.DismissSplitInfoDialog) }
        )
    }

    if (state.isShowSubscribeDialog) {
        SubscribeProductBottomSheet(
            email = state.email,
            sheetState = rememberModalBottomSheetState(),
            onDismiss = { eventHandler(ProductScreenEvent.DismissSubscribeDialog) },
            onClickPrivacyPolicy = { eventHandler(ProductScreenEvent.PrivacyPolicyClick) },
            onEmailChanged = { eventHandler(ProductScreenEvent.EmailChanged(it)) },
            onClickSend = { eventHandler(ProductScreenEvent.SendEmailToNotice) }
        )
    }

    if (state.isShowSuccessAddToBasketDialog) {
        SuccessAddToBasketBottomSheet(
            productDetail = state.product,
            sheetState = rememberModalBottomSheetState(),
            onDismiss = { eventHandler(ProductScreenEvent.DismissSuccessAddToBasketDialog) },
            onNavigateToBasketClick = { eventHandler(ProductScreenEvent.NavigateToBasket) },
            onContinueShoppingClick = { eventHandler(ProductScreenEvent.DismissSuccessAddToBasketDialog) }
        )
    }

    if (state.isShowSuccessSubscribeDialog) {
        SuccessSubscribeProductBottomSheet(
            sheetState = rememberModalBottomSheetState(),
            email = state.email,
            products = state.alternativesProducts.chunked(2),
            onDismiss = { eventHandler(ProductScreenEvent.DismissSuccessSubscribeDialog) },
            onProductClick = {
                eventHandler(
                    ProductScreenEvent.ProductClick(
                        product = it,
                        recommBlockType = ProductViewType.ALTERNATIVES_RECOMMENDED
                    )
                )
            },
            onFavoriteProductClick = {
                eventHandler(
                    ProductScreenEvent.FavoriteClick(
                        product = it,
                        recommBlockType = ProductViewType.ALTERNATIVES_RECOMMENDED
                    )
                )
            }
        )
    }
}

//@Preview
//@Composable
//private fun Preview() {
//    ProductScreenContent(
//        state = ProductScreenState(
//            product = UiProductDetail.Empty.copy(
//                isAvailableToBuy = false,
//                imagesUrls = listOf("1", "2", "3", "4"),
//                fashionYear = "Осень зима 24/25",
//                fashionYearUrl = FashionYearUrl("", "Осень зима 24/25"),
//                brand = "FABIO GAVAZZI",
//                model = "Парка-трансформер из кашемира и шерсти с отделкой из меха соболя",
//                code = "1234567",
//                discountList = listOf(BigDecimal(10)),
//                price = BigDecimal(1440440),
//                discountPrice = BigDecimal(1152020),
//                cashback = BigDecimal(1000),
//                discountByCard = "-3% при оплате онлайн",
//                color = "Black",
//                splitPrice = BigDecimal(45500),
//                otherColor = listOf(
//                    OtherColor(
//                        id = "",
//                        colorHex = "#ffffff",
//                        colorValue = "Серый",
//                        colorXml = "grey",
//                        imageUrl = "https://offline.invalid/",
//                        selected = true
//                    ),
//                    OtherColor(
//                        id = "",
//                        colorHex = "#ffffff",
//                        colorValue = "Серый",
//                        colorXml = "grey",
//                        imageUrl = "https://offline.invalid/",
//                        selected = false
//                    ),
//                    OtherColor(
//                        id = "",
//                        colorHex = "#ffffff",
//                        colorValue = "Серый",
//                        colorXml = "grey",
//                        imageUrl = "https://offline.invalid/",
//                        selected = false
//                    ),
//                ),
//                unitSize = MockData.sizesSingleLine.first().unitSize,
//                sizes = emptyList(),
//                btnComponents = listOf(
//                    UiBtnProduct(
//                        id = "",
//                        title = "Другие товары",
//                        subtitle = "COLOMBO",
//                        iconUrl = "",
//                        type = UiBtnProduct.BtnType.Brand,
//                        iconRes = R.drawable.ic_brands
//                    ),
//                    UiBtnProduct(
//                        id = "",
//                        title = "Смотреть все",
//                        subtitle = "Пальто",
//                        iconUrl = "",
//                        type = UiBtnProduct.BtnType.Section,
//                        iconRes = R.drawable.ic_hanger
//                    ),
//                    UiBtnProduct(
//                        id = "",
//                        title = "Смотреть все",
//                        subtitle = "Пальто COLOMBO",
//                        iconUrl = "",
//                        type = UiBtnProduct.BtnType.BrandSection,
//                        iconRes = R.drawable.ic_hanger_brand
//                    ),
//                ),
//            ),
//            setList = MockData.listProducts,
//            imageOnTheModel = MockData.listProducts.take(2),
//            alternativesProducts = MockData.listProducts,
//            watchRecentlyProducts = MockData.listProducts,
//            contentItems = ProductScreenContentItem.entries
//        ),
//        scrollState = rememberLazyListState(),
//        imageLoader = MockData.imageLoader
//    ) { }
//}