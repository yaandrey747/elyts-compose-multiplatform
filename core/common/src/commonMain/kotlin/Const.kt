object Const {
    const val TIMEOUT_READ = 60_000L
    const val TIMEOUT_CALL = 60_000L
    const val TIMEOUT_CONNECT = 60_000L
    const val TIMEOUT_WRITE = 60_000L

    const val BASE_API_URL = "https://offline.invalid/"
    const val BASE_DEV_API_URL = "https://offline.invalid/"
    const val TEST_ELYTS_API_FIRST = "https://offline.invalid/"
    const val TEST_ELYTS_API_SECOND = "https://offline.invalid/"

    object RecommendationBlock {
        const val HOME_PAGE: String = "HOME_PAGE"
        const val CATALOG_CATEGORY: String = "CATALOG_CATEGORY"
        const val BRAND_CATEGORY: String = "BRAND_CATEGORY"
        const val SEARCH_ITEMS: String = "SEARCH_ITEMS"
        const val CARD_ALTERNATIVE: String = "CARD_ALTERNATIVE"
        const val EMPTY_BASKET = "EMPTY_BASKET"
        const val EMPTY_FAVORITE = "EMPTY_FAVORITE"
        const val PROFILE_CATEGORY = "PROFILE_CATEGORY"
    }

    object Qualifier {
        object Scope {
            const val PRODUCT_DETAIL_REPOSITORY: String = "PRODUCT_DETAIL_REPOSITORY"
            const val SPLASH_REPOSITORY_SCOPE: String = "SPLASH_REPOSITORY_SCOPE"
            const val SPLASH_USE_CASE_SCOPE: String = "SPLASH_USE_CASE_SCOPE"
        }
    }
}