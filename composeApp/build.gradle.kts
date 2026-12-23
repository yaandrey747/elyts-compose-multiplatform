import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.plugin.KotlinSourceSetTree

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.compose)
    alias(libs.plugins.kotlinx.serialization)
    alias(libs.plugins.buildConfig)
}

kotlin {
    androidTarget {
        //https://www.jetbrains.com/help/kotlin-multiplatform-dev/compose-test.html
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        instrumentedTestVariant.sourceSetTree.set(KotlinSourceSetTree.test)
    }

    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach {
        it.binaries.framework {
            baseName = libs.versions.iosBaseAppName.get()
            isStatic = true
        }
        it.binaries.executable {
            entryPoint = "main"
            freeCompilerArgs += listOf("-Xlinker", "-dead_strip")
            optimized = true // Включает оптимизации
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(compose.components.resources)
            implementation(project(":core:network"))
            implementation(project(":core:compose"))
            implementation(project(":core:common"))
            implementation(project(":core:datastore"))

            implementation(project(":core:analytics:api"))
            implementation(project(":core:analytics:impl"))

            implementation(project(":core:navigation"))
            implementation(project(":core:datastore"))
            implementation(project(":feature:home"))

            implementation(project(":feature:product:data"))
            implementation(project(":feature:product:domain"))
            implementation(project(":feature:product:presentation"))

            implementation(project(":feature:favorite:data"))
            implementation(project(":feature:favorite:domain"))
            implementation(project(":feature:favorite:presentation"))

            implementation(project(":feature:splash:data"))
            implementation(project(":feature:splash:domain"))
            implementation(project(":feature:splash:presentation"))

            implementation(project(":feature:welcome:data"))
            implementation(project(":feature:welcome:domain"))
            implementation(project(":feature:welcome:presentation"))

            implementation(project(":feature:onboarding:data"))
            implementation(project(":feature:onboarding:domain"))
            implementation(project(":feature:onboarding:presentation"))

            implementation(project(":feature:brands:data"))
            implementation(project(":feature:brands:domain"))
            implementation(project(":feature:brands:presentation"))

            implementation(project(":feature:select-city:data"))
            implementation(project(":feature:select-city:domain"))
            implementation(project(":feature:select-city:presentation"))

            implementation(project(":data"))
            implementation(project(":domain"))

            implementation(libs.kermit)

            implementation(libs.koin.core)
            implementation(libs.koin.compose)
        }

//        commonTest.dependencies {
//            implementation(kotlin("test"))
//            @OptIn(ExperimentalComposeLibrary::class)
//            implementation(compose.uiTest)
//            implementation(libs.kotlinx.coroutines.test)
//        }

        androidMain.dependencies {
            implementation(libs.kotlinx.coroutines.android)
            implementation(libs.koin.android)
            implementation(libs.androidx.activityCompose)
            implementation(libs.androidx.activity.ktx)
        }
    }
}

android {
    namespace = "elyts.ru.composeapp"
    compileSdk = libs.versions.compileSdkVersion.get().toInt()

    defaultConfig {
        minSdk = libs.versions.androidSdkVersion.get().toInt()
        targetSdk = libs.versions.targetSdk.get().toInt()

        applicationId = "org.example.catalogdemo"
        versionCode = libs.versions.versionCode.get().toInt()
        versionName = libs.versions.versionName.get()

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        buildConfig = true
    }
}

//https://developer.android.com/develop/ui/compose/testing#setup
dependencies {
//    androidTestImplementation(libs.androidx.uitest.junit4)
//    debugImplementation(libs.androidx.uitest.testManifest)
}

buildConfig {
    buildConfigField(String::class.java, "VERSION_NAME", libs.versions.versionName.get())
//    buildConfigField(String::class.java, "VERSION_CODE", libs.versions.versionCode.get())
    buildConfigField(
        String::class.java,
        "VERSION_CODE",
        provider { libs.versions.versionCode.get() })
    useKotlinOutput {
        topLevelConstants = true
    }    // forces the outputType to 'kotlin', generating top-level declarations
    useKotlinOutput { internalVisibility = false }
}
