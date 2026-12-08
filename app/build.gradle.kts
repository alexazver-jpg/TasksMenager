// app/build.gradle.kts — главный файл сборки Android-приложения (Kotlin + Jetpack Compose + JSON).
// Готовая связка: AGP 9.1.0 ↔ Gradle 9.3.1 (wrapper) ↔ compileSdk 37 (BOM 2026.09 требует платформу 37,
// её workflow ставит через sdkmanager: platforms;android-37 + build-tools;37.0.0) ↔ Compose BOM 2026.09.00.
// УРОКИ 24–58 (как НЕ падает сборка):
//  - plugins{} модуля: ТОЛЬКО id("com.android.application") version "9.1.0". НЕ alias(libs.plugins…)
//    (каталог libs недоступен в plugins-блоке Gradle 9 → «Unresolved reference 'libs'») и НЕ id kotlin.*
//    (AGP 9.1.0 уже несёт KGP 2.2.21 на buildscript-classpath; явная строка давала «already on classpath
//    with unknown version»). Версия AGP — единственный источник: TOML [plugins] (android-application).
//  - Корневой build.gradle.kts и settings.gradle.kts не объявляют kotlin.* (только AGP).
//  - Kotlin-плагин «приходит» от AGP 9.1.0 (bundle); отдельно его версия нигде не нужна.

plugins {
    id("com.android.application") version "9.1.0"
}

android {
    namespace = "com.example.tasksmenager"

    // compileSdk 37: BOM 2026.09.00 (Compose 1.12.1) требует платформу 37 (библиотеки animation-core 1.12.1
    // собраны против 37; на 35 AGP падал «requires libraries … compile against version 37 or later»).
    // Платформа android-37 НЕ в образе ubuntu-latest (там 35) — её ставит workflow (sdkmanager).
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.tasksmenager"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release { isMinifyEnabled = false; proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro") }
        debug { applicationIdSuffix = ".debug" }
    }

    buildFeatures { compose = true }
    // composeOptions пусто (kotlinCompilerExtensionVersion не ставим — BOM диктует версии).
    sourceSets["main"].java.srcDirs("src/main/java")
}

dependencies {
    // Каталог libs доступен ТОЛЬКО в dependencies{} (не в plugins{}) — TOML подключён в settings через
    // dependencyResolutionManagement + version catalogs.
    implementation(libs.androidx.core)
    implementation(libs.androidx.lifecycle)
    implementation(libs.androidx.activity)

    implementation(platform(libs.compose.bom))
    implementation(libs.compose.material3)
    implementation(libs.compose.ui)
    debugImplementation(libs.compose.ui.tooling.preview)
    debugImplementation(libs.compose.ui.tooling)
    implementation(libs.compose.foundation)
    implementation(libs.compose.runtime)
    implementation(libs.compose.material.icons.core)

    implementation(libs.kotlinx.serialization.json)
}