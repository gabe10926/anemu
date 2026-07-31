// ISU - Integrated System UI
// build.gradle.kts (root): Declares project-wide plugins without applying them
// Key plugins: AGP 8.7, Kotlin 2.1, KSP for Room/Hilt annotation processing, Hilt DI

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.hilt) apply false
}
