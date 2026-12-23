package di

import dev.icerock.moko.permissions.ios.PermissionsController
import org.koin.dsl.module

typealias PermissionsControllerProtocol = dev.icerock.moko.permissions.PermissionsController

actual val composeModule = module {
    single<PermissionsControllerProtocol> { PermissionsController() }
}