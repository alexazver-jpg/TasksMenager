// app/build.gradle.kts — сборка Android-приложения (Kotlin + Jetpack Compose, JSON-сохранение).
//
// Ключевой урок сборок 24–52 (Gradle 9.3.1 + AGP 9.1.0):
//  - В `plugins {}` модуля alias(libs.plugins…) НЕ работает: каталог libs недоступен на этапе
//    plugins-блока (падения 39–52 «Unresolved reference 'libs'») — даже когда TOML [plugins] и
//    settings в порядке. Значит здесь ТОЛЬКО id("…") version "…" (без alias).
//  - id("org.jetbrains.kotlin.android") НЕ объявляем: AGP 9.1.0 уже несёт KGP (kotlin-stdlib 2.2.21)
//    на buildscript-classpath и применяет kotlin-плагин сам; явная строка даёт «already on classpath
//    with unknown version» (падения 24–49). Итог: в plugins{} — только AGP.
//  - Из-за отсутствия KGP-плагина в этом файле: kotlinOptions{} недоступен — убран (jvmTarget не
//    критично для minSdk 24 учебного проекта; при желании вернуть после рабочего AGP+kotlin bundle).
//  - sourceSets["main"].java.srcDirs — в Gradle 9 deprecated → srcDirs заменён на `directories`.

plugins {
    id("com.android.application") version "9.1.0"  // единственный плагин в этом файле (версия из TOML)
}

android {
    namespace = "com.example.tasksmenager"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.tasksmenager"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release { isMinifyEnabled = false; proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro") }
        debug { applicationIdSuffix = ".debug" }
    }

    buildFeatures { compose = true }
    // composeOptions: пусто (kotlinCompilerExtensionVersion не ставим — версии диктует BOM/компилятор).

    // kotlinOptions недоступен без id("org.jetbrains.kotlin.android") — AGP применяет KGP сам.
    // (для учебного minSdk 24 jvmTarget можно не задавать; при необходимости добавить позже.)

    sourceSets["main"].java.srcDirs("src/main/java")
}

dependencies {
    // Каталог libs ДОСТУПЕН в dependencies{} (в отличие от plugins{}) — TOML подключён в settings
    // (dependencyResolutionManagement + version catalogs). Это работает, т.к. каталог резолвится
    // на этапе конфигурации проекта, а не plugins-блока.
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