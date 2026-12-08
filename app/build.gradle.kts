// app/build.gradle.kts — главный файл сборки Android-приложения (Kotlin + Jetpack Compose, JSON-сохранение).
// УРОКИ сборок 24–49 (Gradle 9.3.1 + AGP 9.1.0, образ ubuntu-latest с platforms;android-35):
//  1) В `plugins {}` модуля НЕЛЬЗЯ `alias(libs.plugins…)` — каталог libs недоступен на этапе plugins-блока
//     Gradle 9 → «Unresolved reference 'libs'» (падения 39–44). Здесь только `id("…") version "…"`.
//  2) НЕ объявлять `id("org.jetbrains.kotlin.android")`/`kotlin.plugin.compose`/`serialization` в
//     plugins{} модуля: AGP 9.1.0 сам несёт kotlin-stdlib 2.2.21 на buildscript-classpath и применяет
//     kotlin-плагин; явная строка давала «already on classpath with an unknown version» (падения 24–49).
//     Итог: в plugins{} модуля — только AGP. Всё, что нужно kotlin, приходит от AGP (bundle KGP).
//  3) Корневой build.gradle.kts и settings.gradle.kts НЕ содержат kotlin.* (нет конфликтующего реестра).
//  4) Версии: AGP 9.1.0 (требует Gradle 9.3.1), compileSdk 35, Compose BOM 2026.09.00 (задание),
//     Kotlin 2.2.21 (совпадает с classpath AGP). KSP задекларирован в TOML, не применяется (нет кода).
plugins {
    id("com.android.application") version "9.1.0"  // AGP: модуль = Android-приложение
}

android {
    namespace = "com.example.tasksmenager"

    compileSdk = 35  // платформа android-35 предустановлена в образе ubuntu-latest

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