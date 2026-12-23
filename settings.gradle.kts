rootProject.name = "Elyts"

pluginManagement {
    repositories {
        google {
            content { 
              	includeGroupByRegex("com\\.android.*")
              	includeGroupByRegex("com\\.google.*")
              	includeGroupByRegex("androidx.*")
              	includeGroupByRegex("android.*")
            }
        }
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositories {
        google {
            content { 
              	includeGroupByRegex("com\\.android.*")
              	includeGroupByRegex("com\\.google.*")
              	includeGroupByRegex("androidx.*")
              	includeGroupByRegex("android.*")
            }
        }
        mavenCentral()
    }
}
include(":composeApp")

include(":core:compose")
include(":core:common")
include(":core:navigation")
include(":core:analytics:api")
include(":core:analytics:impl")
include(":core:network")
include(":core:datastore")

include(":data")
include(":domain")

include(":feature:location")

include(":feature:home")
include(":feature:product:data")
include(":feature:product:domain")
include(":feature:product:presentation")

include(":feature:favorite:data")
include(":feature:favorite:domain")
include(":feature:favorite:presentation")

include(":feature:onboarding:data")
include(":feature:onboarding:domain")
include(":feature:onboarding:presentation")

include(":feature:splash:data")
include(":feature:splash:domain")
include(":feature:splash:presentation")

include(":feature:welcome:data")
include(":feature:welcome:domain")
include(":feature:welcome:presentation")

include(":feature:brands:data")
include(":feature:brands:domain")
include(":feature:brands:presentation")

include(":feature:select-city:data")
include(":feature:select-city:domain")
include(":feature:select-city:presentation")
