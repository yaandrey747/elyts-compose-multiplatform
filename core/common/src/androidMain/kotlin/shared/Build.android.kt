package shared

import elyts.ru.core.common.BuildConfig

actual fun isDebugBuild(): Boolean {
    return BuildConfig.DEBUG
}