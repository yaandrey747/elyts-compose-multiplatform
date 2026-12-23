package di

import dev.icerock.moko.permissions.PermissionsController
import dev.icerock.moko.permissions.PermissionsControllerImpl
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

actual val composeModule = module {
    singleOf(::PermissionsControllerImpl) bind PermissionsController::class
}