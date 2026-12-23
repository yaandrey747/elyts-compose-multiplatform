plugins {
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.compose)
    alias(libs.plugins.kotlinx.serialization)
}

kotlin {
    androidTarget()
    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach {
        it.binaries.framework {
            baseName = libs.versions.iosBaseAppName.get()
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:compose"))
            implementation(project(":core:common"))
            api(libs.tiamat.navigation)
            api(libs.tiamat.navigation.koin)
        }

        androidMain.dependencies {
            implementation(libs.androidx.activityCompose)
        }
    }
}

android {
    namespace = "elyts.ru.core.navigation"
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