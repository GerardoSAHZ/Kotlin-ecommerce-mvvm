// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.kotlin.kapt) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.ktlint) apply false

    id("com.google.devtools.ksp") version "2.3.2" apply false
    id("com.google.dagger.hilt.android") version "2.56.1" apply false
}

// Fast local feedback: static analysis only (detekt + ktlint).
// Used by the pre-commit hook (.githooks/pre-commit) and runnable manually via ./gradlew fastChecks
tasks.register("fastChecks") {
    group = "verification"
    description = "Runs fast static analysis: detekt + ktlint."
    dependsOn(":app:detekt", ":app:ktlintCheck")
}