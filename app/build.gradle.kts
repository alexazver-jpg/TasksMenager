// build.gradle.kts модуля app — главный файл сборки самого Android-приложения.
// Здесь: версия Android SDK, зависимости (Compose из BOM), настройки Kotlin/Compose, подпись и т.д.
//
// ГРАДЛ 9 — ПРАВИЛО ДЛЯ ПЛАГИНОВ (урок падений 24–40):
//  - В app/build.gradle.kts `plugins {}` НЕ может использовать `alias(libs.plugins…)`: каталог `libs`
//    резолвится ПОЗЖЕ, чем выполняется блок plugins корневого/первого buildscript — Gradle 9 отдаёт
//    «Unresolved reference 'libs'» (падения 39–40). Поэтому здесь ТОЛЬКО `id("…") version "…"`.
//  - Версии пишем один раз здесь (явные id+version) — НИГДЕ больше (корень и settings не объявляют
//    kotlin.*; в корне только AGP тем же способом). Это и есть «единственный источник версии».
//  - Не путаем: Compose BOM управляет версиями БИБЛИОТЕК (compose-*), а НЕ compose-compiler plugin —
//    версию компилятора-плагина (2.0.21) указываем здесь явно.

plugins {
    // AGP 9.1.0: превращает модуль в Android-приложение. Версия — один источник (здесь), не TOML-alias.
    id("com.android.application") version "9.1.0"
    // Kotlin в Android-модуле. Явная версия 2.0.21 (совпадает с [versions].kotlin в TOML — только для
    // библиотек org.jetbrains.kotlinx:*; сам плагин здесь).
    id("org.jetbrains.kotlin.android") version "2.0.21"
    // Compose compiler plugin (обрабатывает @Composable). BOM управляет версиями библиотек, не им.
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21"
    // Kotlin Serialization: @Serializable + Json для сохранения задач в JSON.
    id("org.jetbrains.kotlin.plugin.serialization") version "2.0.21"
    // KSP НЕ применяем (нет генерации кода — учебный плагин задекларирован в TOML и Комментарии.md).
}

android {
    // Пространство имён (namespace) — уникальный идентификатор приложения в Android.
    // Должно совпадать с package в AndroidManifest.xml и с путём java-пакетов.
    namespace = "com.example.tasksmenager"

    // compileSdk — версия SDK, против которой КОМПИЛИРУЕТСЯ код (доступные API).
    // 35 = Android 15 (VanillaIceCream); платформа android-35 предустановлена в образе ubuntu-latest
    // (ставить её через sdkmanager не нужно — это и убирало «Failed to find Platform SDK android-37»).
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.tasksmenager"  // уникальный ID пакета в магазине/на устройстве
        minSdk = 24                                 // минимальная поддерживаемая версия Android (Android 7.0+)
        targetSdk = 35                              // версия, под которую приложение «заточено» (поведение системы)
        versionCode = 1
        versionName = "1.0"                         // видимая пользователю версия
    }

    buildTypes {
        release {
            // Релиз: выключаем отладочную информацию/сжатие — для учебного проекта minify=false,
            // чтобы стек-трейсы при ошибках читались проще.
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        debug {
            // Debug: отладочные символы включены, подпись — отладочный ключ (по умолчанию).
            applicationIdSuffix = ".debug"  // debug и release ставятся рядом (удобно для обучения)
        }
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        // Пусто намеренно: kotlinCompilerExtensionVersion не ставим — версии диктует BOM/компилятор.
    }

    kotlinOptions {
        jvmTarget = "17"  // Android 14+ требует минимум JVM 17 байткода; совместимо с minSdk 24.
    }

    sourceSets["main"].java.srcDirs("src/main/java")
}