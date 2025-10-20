plugins {
    alias(libs.plugins.android.application) apply false
    id("com.android.library") version "8.13.0" apply false
    alias(libs.plugins.jetbrains.kotlin.android) apply false
    alias(libs.plugins.google.ksp) apply false
}
