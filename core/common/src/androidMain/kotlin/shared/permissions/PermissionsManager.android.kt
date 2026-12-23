package shared.permissions

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

@Composable
actual fun createPermissionsManager(callback: PermissionCallback): PermissionsManager {
    return remember { PermissionsManager(callback) }
}

/**
 * Composable helper for permission checking
 *
 * onDenied contains lambda for request permission
 *
 * @param permission permission for request
 * @param onGranted composable for [PackageManager.PERMISSION_GRANTED]
 * @param onDenied composable for [PackageManager.PERMISSION_DENIED]
 */
@Composable
fun ComposablePermission(
    permission: String,
    onDenied: () -> Unit,
    onGranted: () -> Unit,
) {
    val ctx = LocalContext.current
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) {
        if (it) {
            onGranted()
        } else {
            onDenied()
        }
    }

    if (ContextCompat.checkSelfPermission(
            /* context = */ ctx,
            /* permission = */ permission
        ) == PackageManager.PERMISSION_GRANTED
    ) {
        onGranted()
    } else {
        LaunchedEffect(Unit) {
            launcher.launch(permission)
        }
    }
}

/**
 * Composable helper for permission checking
 *
 * onDenied contains lambda for request permission
 *
 * @param permissions permissions for request
 * @param onGranted composable for [PackageManager.PERMISSION_GRANTED]
 * @param onDenied composable for [PackageManager.PERMISSION_DENIED]
 */
@Composable
fun ComposablePermissions(
    permissions: List<String>,
    onDenied: () -> Unit,
    onGranted: () -> Unit,
) {
    val ctx = LocalContext.current
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        if (result.values.all { it }) {
            onGranted()
        } else {
            onDenied()
        }
    }

    if (listOf(
            permissions.any {
                ContextCompat.checkSelfPermission(
                    ctx,
                    it
                ) == PackageManager.PERMISSION_GRANTED
            }
        ).all { it }
    ) {
        onGranted()
    } else {
        LaunchedEffect(Unit) {
            launcher.launch(permissions.toTypedArray())
        }
    }
}

@Composable
fun ComposablePermissions(
    permissions: List<String>,
    onDenied: () -> Unit,
    onGranted: () -> Unit,
    onGrantedSingle: () -> Unit,
) {
    val ctx = LocalContext.current
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        when {
            result.values.all { it } -> onGranted()
            result.values.firstOrNull { it } != null -> onGrantedSingle()
            else -> onDenied()
        }
    }

    LaunchedEffect(Unit) {
        val list = listOf(permissions.any {
            ContextCompat.checkSelfPermission(
                ctx, it
            ) == PackageManager.PERMISSION_GRANTED
        })
        when {
            list.all { it } -> onGranted()
            list.any { it } -> onGrantedSingle()
            else -> launcher.launch(permissions.toTypedArray())
        }
    }
}

fun checkPermissionGranted(
    context: Context,
    permission: String,
): Boolean {
    return ContextCompat.checkSelfPermission(
        context,
        permission
    ) == PackageManager.PERMISSION_GRANTED
}

fun checkPermissionsGranted(
    context: Context,
    permission: List<String>,
): Boolean {
    return permission.all {
        ContextCompat.checkSelfPermission(
            context, it
        ) == PackageManager.PERMISSION_GRANTED
    }
}

fun checkPermissionsGrantedSingle(
    context: Context,
    permission: List<String>,
): Boolean {
    return permission.any {
        ContextCompat.checkSelfPermission(
            context, it
        ) == PackageManager.PERMISSION_GRANTED
    }
}

actual class PermissionsManager actual constructor(private val callback: PermissionCallback) :
    PermissionHandler {

    @Composable
    override fun askPermission(permission: PermissionType) {
        val context = LocalContext.current


        when (permission) {
            PermissionType.CAMERA -> {
                val launcher = rememberLauncherForActivityResult(
                    ActivityResultContracts.RequestPermission()
                ) { isGranted ->
                    if (isGranted) {
                        callback.onPermissionStatus(permission, PermissionStatus.GRANTED)
                    } else {
                        callback.onPermissionStatus(permission, PermissionStatus.DENIED)
                    }
                }

                val isGranted = checkPermissionGranted(context, Manifest.permission.CAMERA)

                LaunchedEffect(isGranted) {
                    if (isGranted) {
                        callback.onPermissionStatus(
                            permission, PermissionStatus.GRANTED
                        )
                    } else {
                        launcher.launch(Manifest.permission.CAMERA)
                    }
                }
            }

            PermissionType.GALLERY -> {
                // Granted by default because in Android GetContent API does not require any
                // runtime permissions, and i am using it to access gallery in my app
                callback.onPermissionStatus(
                    permission, PermissionStatus.GRANTED
                )
            }

            PermissionType.LOCATION -> {
                val launcher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.RequestMultiplePermissions()
                ) { result ->
                    when {
                        result.values.all { it } -> callback.onPermissionStatus(
                            permission, PermissionStatus.GRANTED
                        )

                        result.values.firstOrNull { it } != null -> callback.onPermissionStatus(
                            permission, PermissionStatus.GRANTED
                        )

                        else -> callback.onPermissionStatus(
                            permission, PermissionStatus.DENIED
                        )
                    }
                }

                val isGranted = checkPermissionsGrantedSingle(
                    context = context, permission = listOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )

                LaunchedEffect(isGranted) {
                    if (isGranted) {
                        callback.onPermissionStatus(
                            permission, PermissionStatus.GRANTED
                        )
                    } else {
                        launcher.launch(
                            arrayOf(
                                Manifest.permission.ACCESS_FINE_LOCATION,
                                Manifest.permission.ACCESS_COARSE_LOCATION
                            )
                        )
                    }
                }
            }
        }
    }


    @Composable
    override fun isPermissionGranted(permission: PermissionType): Boolean {
        val context = LocalContext.current
        return when (permission) {
            PermissionType.CAMERA -> {
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.CAMERA
                ) == PackageManager.PERMISSION_GRANTED
            }

            PermissionType.GALLERY -> {
                // Granted by default because in Android GetContent API does not require any
                // runtime permissions, and i am using it to access gallery in my app
                true
            }

            PermissionType.LOCATION -> {
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED ||
                        ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                        ) == PackageManager.PERMISSION_GRANTED
            }
        }
    }

    @Composable
    override fun launchSettings() {
        val context = LocalContext.current
        Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.fromParts("package", context.packageName, null)
        ).also {
            context.startActivity(it)
        }
    }
}