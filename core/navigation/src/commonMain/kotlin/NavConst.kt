import kotlinx.serialization.Serializable

object NavConst {
    object Route {
        const val ROOT: String = "ROOT"
        const val MAIN: String = "MAIN"
        const val SPLASH: String = "SPLASH"
        const val ONBOARDING: String = "ONBOARDING"
        const val WELCOME: String = "WELCOME"
        const val HOME: String = "HOME"
        const val CATALOG: String = "CATALOG"
        const val BRANDS: String = "BRANDS"
        const val BASKET: String = "BASKET"
        const val PROFILE: String = "PROFILE"
        const val SEARCH: String = "SEARCH"
        const val FAVORITES: String = "FAVORITES"
        const val PRODUCT: String = "PRODUCT"
        const val TABLE_SIZES: String = "PRODUCT"
        const val AUTHORIZATION: String = "AUTHORIZATION"
        const val REGISTRATION: String = "REGISTRATION"
        const val RESET_PASSWORD: String = "RESET_PASSWORD"
        const val IMAGE_VIEWER_SCREEN: String = "IMAGE_VIEWER_SCREEN"
    }

    object RouteFlow {
        const val HOME_FLOW: String = "HOME_FLOW"
        const val BRANDS_FLOW: String = "BRANDS_FLOW"
        const val CATALOG_FLOW: String = "CATALOG_FLOW"
        const val BASKET_FLOW: String = "BASKET_FLOW"
        const val PROFILE_FLOW: String = "PROFILE_FLOW"
    }

    object Arguments {
        @Serializable
        data class ProductDetailScreenArgs(
            val productId: String,
            val sectionId: String?,
            val recommendationBlock: String?
        )

        @Serializable
        data class ImageViewerFullScreenArgs(
            val currentPosition: Int,
            val images: List<String>
        )
    }
}