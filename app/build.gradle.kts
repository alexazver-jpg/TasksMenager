// build.gradle.kts модуля app — главный файл сборки Android-приложения (Kotlin + Compose + JSON).
// Рабочая конфигурация: Gradle 8.10.2 (wrapper) + AGP 8.7.3 (TOML). В Gradle 8.x каталог libs
// доступен в plugins{} через alias — используем его (падений «Unresolved reference 'libs'» нет,
// это была особенность Gradle 9). Kotlin-плагин объявляем ОДИН раз здесь (версия из TOML [plugins]).

plugins {
    alias(libs.plugins.android.application)  // AGP 8.7.3 — версия из libs.versions.toml [plugins]
    alias(libs.plugins.kotlin.android)       // Kotlin 2.0.21 — тоже из TOML (единственный источник)
    alias(libs.plugins.kotlin.compose)       // Compose compiler plugin (BOM диктует версии библиотек)
    alias(libs.plugins.kotlin.serialization) // @Serializable для JSON
    // KSP: версия задекларирована в TOML/Комментарии.md, но не применяется (нет генерации кода).
}

android {
    namespace = "com.example.tasksmenager"
    compileSdk = 37  // платформа android-35 предустановлена в образе ubuntu-latest (не ставим вручную)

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
    // composeOptions: пусто — kotlinCompilerExtensionVersion не ставим (версии диктует BOM/компилятор).
    kotlinOptions { jvmTarget = "17" }  // Android 14+ требует минимум JVM 17; совместимо с minSdk 24.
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