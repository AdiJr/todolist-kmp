plugins {
    // this is necessary to avoid the plugins to be loaded multiple times
    // in each subproject's classloader
    alias(libs.plugins.androidApplication) apply false
    alias(libs.plugins.androidMultiplatformLibrary) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.detekt)
}

// Static analysis for the whole repo: run `./gradlew detekt`. Rules live in config/detekt/detekt.yml.
detekt {
    buildUponDefaultConfig.set(true)
    config.setFrom(file("config/detekt/detekt.yml"))
    source.setFrom(
        "shared/src",
        "androidApp/src",
    )
    parallel.set(true)
}

dependencies {
    detektPlugins(libs.detekt.ktlintWrapper)
    detektPlugins(libs.detekt.composeRules)
}
