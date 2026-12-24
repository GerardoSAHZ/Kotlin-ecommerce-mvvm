// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.kotlin.kapt) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.ktlint) apply false
    alias(libs.plugins.sonarqube)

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

// SonarCloud analysis: quality gate, code smells, vulnerabilities and coverage history.
// In CI the scan runs in the "Unit tests" job after the coverage gate (SONAR_TOKEN secret).
// Locally: $env:SONAR_TOKEN="<token>"; .\gradlew.bat sonar
//
// Only analysis-wide properties belong here (project key, organization, host). Module-scoped
// ones are NOT propagated to subprojects, so the JaCoCo path is set in app/build.gradle.kts.
sonar {
    properties {
        property("sonar.projectKey", "GerardoSAHZ_Kotlin-ecommerce-mvvm")
        property("sonar.organization", "gerardosahz")
        property("sonar.host.url", "https://sonarcloud.io")
    }
}