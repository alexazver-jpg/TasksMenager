// build.gradle.kts модуля app — главный файл сборки самого Android-приложения.
// Здесь: версия Android SDK, зависимости (Compose из BOM), настройки Kotlin/Compose, подпись и т.д.
//
// ВАЖНО ПРО ПЛАГИНЫ (урок из падения сборки 25 «Cannot add extension with name 'kotlin'...»):
//  - В Gradle 9.x плагин `org.jetbrains.kotlin.android` регистрирует расширение 'kotlin' в проекте.
//    Если тот же плагин объявлен ДВАЖДЫ (например, apply false в корневом build.gradle.kts И тут же
//    version явно в блоке plugins модуля), Gradle падает с «Cannot add extension with name 'kotlin',
//    as there is an extension already registered». Поэтому: версия НЕ пишется руками в этом блоке —
//    она приходит из libs.versions.toml (alias(libs.plugins.kotlin.android)), а apply false в корне
//    не создаёт расширение (только объявляет версию); расширение создаёт ровно этот apply в модуле.
//  - Аналогично не дублируем compose (версия из BOM) и serialization.

plugins {
    // Версии — только из libs.versions.toml (через alias). НЕ пишем `version = "..."` руками:
    // в Gradle 9.x рукописная версия рядом с alias создаёт дубль регистрации плагина («the plugin is
    // already on the classpath with an unknown version» / «Cannot add extension 'kotlin'»).
    // ВАЖНО (урок сборки 24–26): kotlin.android / kotlin.compose / serialization / ksp НЕ объявляем
    // в корневом build.gradle.kts вообще (даже с apply false) — Gradle 9 считает их «on classpath with
    // unknown version» и модуль app не может их потом применить с каталог-версией. Объявление версии
    // происходит через version catalog (libs.versions.toml[plugins]), а ПРИМЕНЕНИЕ — только здесь.
    // Единственная строка корня, которая уцелела (AGP без конфликта расширения) — перенесена ниже.
    alias(libs.plugins.android.application)  // AGP: превращает модуль в Android-приложение
    alias(libs.plugins.kotlin.android)       // поддержка Kotlin в Android-модуле (версия из TOML)
    alias(libs.plugins.kotlin.compose)       // Compose compiler plugin (версия из BOM — не дублируем!)
    alias(libs.plugins.kotlin.serialization) // @Serializable для JSON
    // KSP объявлен в TOML, но не применяется: в этом проекте нет генерации кода (задача — обучение).
}

android {
    // Пространство имён (namespace) — уникальный идентификатор приложения в Android.
    // Должен совпадать с package в AndroidManifest.xml и с путём java-пакетов.
    namespace = "com.example.tasksmenager"

    // compileSdk — версия SDK, против которой КОМПИЛИРУЕТСЯ код (доступные API).
    // ВАЖНО (урок для новичка, зафиксирован и в .github/workflows/build.yml): пакет
    // 'platforms;android-37' НЕ входит в образ ubuntu-latest (там только android-35), а AGP 8.7
    // падает с «Failed to find Platform SDK with path: platforms;android-37», если платформа не
    // установлена. Ставить её в CI можно, но проще и надёжнее Держать compileSdk=35: Compose BOM
    // 2026.09.00 собирает библиотеки и против 35 (платформа образа), и сборка проходит без
    // установки пакетов в раннере. Значение 35 совпадает с targetSdk/minSdk-планом платформы.
    compileSdk = 35

    // Версия приложения (внутренняя, для сравнения «новее/старее» на устройстве).
    // Меняется при каждом релизе: 1 -> 2 -> 3 ... (пользователь её не видит).
    defaultConfig {
        applicationId = "com.example.tasksmenager"  // уникальный ID пакета в магазине/на устройстве
        minSdk = 24                                 // минимальная поддерживаемая версия Android (Android 7.0+)
        targetSdk = 35                              // версия, под которую приложение «заточено» (поведение системы)
        versionCode = 1
        versionName = "1.0"                         // видимая пользователю версия
    }

    // Типы сборки: debug (отладка) и release (релиз).
    buildTypes {
        release {
            // В релизе выключаем отладочную информацию и включаем сжатие (shrink) — для учебного проекта
            // оставляем minifyEnabled=false, чтобы проще было читать стек-трейсы при ошибках.
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        debug {
            // Debug-сборка: отладочные символы включены, подпись — отладочный ключ (по умолчанию).
            applicationIdSuffix = ".debug"  // чтобы debug и release ставились рядом (удобно для обучения)
        }
    }

    // Compose: говорим AGP, что в модуле используется Jetpack Compose (включает compose-compiler).
    buildFeatures {
        compose = true
    }

    // Compose compiler: версия НЕ задаётся руками — её даёт BOM (compose-bom в libs.versions.toml).
    // Это ключевое правило современной Compose-разработки: «версионируй BOM, а не compiler».
    composeOptions {
        // Пусто намеренно: kotlinCompilerExtensionVersion не ставим — версию диктует BOM.
    }

    // Kotlin: включаем поддержку Compose и JVM target.
    kotlinOptions {
        jvmTarget = "17"  // Android 14+ требует минимум JVM 17 байткода; совместимо с minSdk 24.
        // В Kotlin 2.0 плагин compose сам выставляет compiler version через BOM — дублировать не нужно.
    }

    // Источник тестового кода (не используется в учебном проекте, но структура правильная).
    sourceSets["main"].java.srcDirs("src/main/java")
}

// Зависимости модуля app. ВНИМАНИЕ: у Compose-библиотек НЕТ версий — их раздаёт BOM.
dependencies {
    // ---- Ядерные библиотеки AndroidX ----
    implementation(libs.androidx.core)            // KTX-расширения ядра (Context, Bundle и т.д.)
    implementation(libs.androidx.lifecycle)       // Lifecycle (ViewModel/LiveData)-расширения для Compose
    implementation(libs.androidx.activity)        // Activity, которая умеет Compose (ComponentActivity.setContent)

    // ---- Compose: ВСЕ версии приходят из BOM (libs.versions.toml -> composeBom) ----
    // Подключаем сам BOM: одну строку, которая фиксирует версии всех compose-* ниже.
    implementation(platform(libs.compose.bom))
    // Материал 3 — современный набор виджетов (Button, Card, Scaffold, TopAppBar и т.д.).
    implementation(libs.compose.material3)
    // UI-ядро Compose: измерение, отрисовка, модификаторы (Modifier, Box, Column, Row).
    implementation(libs.compose.ui)
    // Инструменты предпросмотра в Android Studio (@Preview). Это debug-артефакт: не в релизной сборке.
    debugImplementation(libs.compose.ui.tooling.preview)
    // Отладка: показывает размеры/семантику компонуемых элементов (только debug-сборка).
    debugImplementation(libs.compose.ui.tooling)

    // ---- Kotlinx Serialization JSON: превращает объекты Task в JSON-строку и обратно ----
    implementation(libs.kotlinx.serialization.json)
}

// KSP: если бы мы использовали генерацию кода (например, room), здесь был бы ksp(libs.что-то).
// В учебном проекте код пишем вручную — KSP не подключаем, но версия задекларирована в TOML и объяснена в Комментарии.md.