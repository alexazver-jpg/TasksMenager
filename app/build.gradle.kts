// build.gradle.kts модуля app — главный файл сборки самого Android-приложения.
// Здесь: версия Android SDK, зависимости (Compose из BOM), настройки Kotlin/Compose, подпись и т.д.
//
// Правило Gradle 9 для плагинов (урок сборок 24–35). Раньше версия kotlin-плагина указывалась
// ДВУМЯ способами сразу — каталог [plugins] (libs.versions.toml) + id("…") version в этом блоке —
// и Gradle 9 падал «The request … could not be satisfied because the plugin is already on the classpath
// with an unknown version» (класс пути тянется окружением/AGP без версии; дубль версии = конфликт).
// Теперь:
//  - Версии плагинов объявляются в settings.gradle.kts блок plugins { … apply false } (реестр).
//  - Здесь плагины ПРИМЕНЯЮТСЯ через alias(libs.plugins…) БЕЗ явной version (версия из реестра/TOML).
//  - В корневом build.gradle.kts — только AGP (расширения 'kotlin' не трогает).
// НЕ пишем id("…") version "…" для kotlin.* здесь — это и был дубль.

plugins {
    // Версии НЕ пишем руками: реестр — settings.gradle.kts plugins{ apply false }, версия — TOML [plugins].
    // alias = «применить плагин с версией из реестра» (единственный источник версии, без дубля classpath).
    alias(libs.plugins.android.application)   // AGP: превращает модуль в Android-приложение (версия 9.1.0 в реестре/TOML)
    alias(libs.plugins.kotlin.android)        // поддержка Kotlin в Android-модуле (версия 2.0.21 из реестра)
    alias(libs.plugins.kotlin.compose)        // Compose compiler plugin (BOM управляет версиями БИБЛИОТЕК, не этим плагином)
    alias(libs.plugins.kotlin.serialization)  // @Serializable для JSON
    // KSP не применяем (нет генерации кода); версия задекларирована в TOML и объяснена в Комментарии.md.
}

android {
    // Пространство имён (namespace) — уникальный идентификатор приложения в Android.
    // Должен совпадать с package в AndroidManifest.xml и с путём java-пакетов.
    namespace = "com.example.tasksmenager"

    // compileSdk — версия SDK, против которой КОМПИЛИРУЕТСЯ код (доступные API).
    // 35 = Android 15 (VanillaIceCream): платформа android-35 идёт в образе ubuntu-latest предустановленной,
    // поэтому ставить её через sdkmanager не нужно (это и убирало «Failed to find Platform SDK android-37»).
    // Compose BOM 2026.09.00 отдаёт библиотеки, которые AGP 9.1.0 с compileSdk 35 принимает (урок сборок 18–19:
    // при 37 «requires libraries … compile against version 37 or later» требовал platform 37, которой в образе нет).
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
            // В релизе выключаем отладочную информацию и сжатие (shrink) — для учебного проекта
            // оставляем minifyEnabled=false, чтобы проще было читать стек-трейсы при ошибках.
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        debug {
            // Debug-сборка: отладочные символы включены, подпись — отладочный ключ (по умолчанию).
            applicationIdSuffix = ".debug"  // чтобы debug и release ставились рядом (удобно для обучения)
        }
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        // Пусто намеренно: kotlinCompilerExtensionVersion не ставим — версию диктует BOM.
    }

    kotlinOptions {
        jvmTarget = "17"  // Android 14+ требует минимум JVM 17 байткода; совместимо с minSdk 24.
    }

    sourceSets["main"].java.srcDirs("src/main/java")
}