// build.gradle.kts модуля app — главный файл сборки Android-приложения.
// Здесь: версия SDK, зависимости (Compose из BOM), настройки Kotlin/Compose и т.д.
//
// УРОК сборок 24–44 (Gradle 9, AGP 9.1.0, в образе ubuntu-latest платформы 35):
//  - В `plugins {}` модуля НЕЛЬЗЯ alias(libs.plugins…): каталог `libs` недоступен на этапе plugins-блока
//    Gradle 9 → «Unresolved reference 'libs'» (падения 39–44). Значит: только `id("…") version "…"`.
//  - Версия kotlin-плагина ДОЛЖНА совпадать с версией, которую AGP 9.1.0 кладёт на buildscript-classpath
//    (kotlin-stdlib 2.2.21 в логе 35) — иначе «already on classpath with unknown version» (падения 24–35).
//    Поэтому здесь kotlin.* = 2.2.21, а не 2.0.21.
//  - Корневой build.gradle.kts и settings.gradle.kts НЕ объявляют kotlin.* (у AGP нет расширения 'kotlin').

plugins {
    id("com.android.application") version "9.1.0"       // AGP: превращает модуль в Android-приложение
    id("org.jetbrains.kotlin.android") version "2.2.21" // Kotlin в Android-модуле (== classpath AGP)
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.21"  // Compose compiler plugin
    id("org.jetbrains.kotlin.plugin.serialization") version "2.2.21"  // @Serializable для JSON
    // KSP: версия 2.2.21-1.0.27 задекларирована в TOML/Комментарии.md, но не применяется (нет генерации).
}

android {
    namespace = "com.example.tasksmenager"

    // compileSdk 35: платформа android-35 предустановлена в образе ubuntu-latest (ставить не нужно;
    // это и убирало «Failed to find Platform SDK android-37»). Compose BOM 2026.09 совместим с 35/AGP 9.1.
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.tasksmenager"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        debug { applicationIdSuffix = ".debug" }
    }

    buildFeatures { compose = true }

    composeOptions { }

    kotlinOptions { jvmTarget = "17" }

    sourceSets["main"].java.srcDirs("src/main/java")
}

dependencies {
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