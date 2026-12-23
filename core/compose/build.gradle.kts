plugins {
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.compose)
}

kotlin {
    androidTarget()
    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach {
        it.binaries.framework {
            baseName = "CoreCompose"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:common"))
            implementation(project(":data"))
            implementation(project(":domain"))
            implementation(libs.tiamat.navigation)

            api(libs.permissions.compose)

            api(compose.runtime)
            api(compose.foundation)
            api(compose.material3)
            api(compose.components.resources)
            api(compose.components.uiToolingPreview)
            api(libs.androidx.lifecycle.runtime.compose)
            api(libs.kotlinx.coroutines.core)
            api(libs.coil)
            api(libs.coil.compose)
            api(libs.coil.network.ktor)
            implementation(libs.koin.core)
        }

        androidMain.dependencies {
            api(compose.uiTooling)
            implementation(libs.koin.android)
        }
    }
}

android {
    namespace = "elyts.ru.core.compose"
    compileSdk = libs.versions.compileSdkVersion.get().toInt()

    sourceSets["main"].apply {
        manifest.srcFile("src/androidMain/AndroidManifest.xml")
    }

    defaultConfig {
        minSdk = libs.versions.androidSdkVersion.get().toInt()
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

compose.resources {
    publicResClass = true
    generateResClass = never
}