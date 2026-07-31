// ISU - Integrated System UI
// settings.gradle.kts: Module includes and project directory mappings for multi-module build

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ISU"

include(":app")
include(":core:model")
include(":core:database")
include(":core:emulator-bridge")
include(":core:ui")
include(":core:controller")

project(":core:model").projectDir = file("core/model")
project(":core:database").projectDir = file("core/database")
project(":core:emulator-bridge").projectDir = file("core/emulator-bridge")
project(":core:ui").projectDir = file("core/ui")
project(":core:controller").projectDir = file("core/controller")
