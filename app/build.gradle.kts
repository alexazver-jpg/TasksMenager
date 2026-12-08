// build.gradle.kts модуля app — главный файл сборки Android-приложения.
// Здесь: версия Android SDK, зависимости (Compose из BOM), настройки Kotlin/Compose, подпись и т.д.
//
// ПРАВИЛО Gradle 9 для плагинов (урок сборок 24–43 «…already on the classpath with an unknown version»):
//  - Версии плагинов объявляются ОДИН раз — в [plugins] libs.versions.toml (каталог версий).
//  - Здесь плагины ПРИМЕНЯЮТСЯ через alias(libs.plugins…) БЕЗ явной версии: каталог — единственный
//    источник версии, поэтому «classpath unknown version» (падал на сборках 24–43) не возникает.
//  - Корневой build.gradle.kts и settings.gradle.kts НЕ объявляют kotlin.* (у AGP нет расширения
//    'kotlin' — у AGP дубля нет).
//  - Compose BOM управляет версиями БИБЛИОТЕК (compose-*), а НЕ compose-compiler plugin — его версия
//    приходит из того же TOML (kotlin=2.2.21, согласована с classpath AGP 9.1.0).

plugins {
    // Версия — из каталога (libs.versions.toml [plugins]); alias БЕЗ version (единственный источник).
    alias(libs.plugins.android.application)   // AGP 9.1.0: превращает модуль в Android-приложение
    alias(libs.plugins.kotlin.android)        // Kotlin 2.2.21 (совпадает с classpath AGP — нет конфликта)
    alias(libs.plugins.kotlin.compose)        // Compose compiler plugin
    alias(libs.plugins.kotlin.serialization)  // @Serializable для JSON
    // KSP не применяем (нет генерации кода; версия задекларирована в TOML и объяснена в Комментарии.md).
}

android {
    // Пространство имён (namespace) — уникальный идентификатор приложения в Android.
    // Должен совпадать с package в AndroidManifest.xml и с путём java-пакетов.
    namespace = "com.example.tasksmenager"

    // compileSdk — версия SDK, против которой КОМПИЛИРУЕТСЯ код (доступные API).
    // 35 = Android 15 (VanillaIceCream): платформа android-35 предустановлена в образе ubuntu-latest
    // (ставить вручную не нужно — это и убирало «Failed to find Platform SDK android-37»).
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
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
        debug {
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

dependencies {
    // ---- Ядерные библиотеки AndroidX ----
    implementation(libs.androidx.core)            // KTX-расширения ядра (Context, Bundle и т.д.)
    implementation(libs.androidx.lifecycle)       // Lifecycle (ViewModel/LiveData)-расширения для Compose
    implementation(libs.androidx.activity)        // Activity, которая умеет Compose (ComponentActivity.setContent)

    // ---- Compose: ВСЕ версии приходят из BOM (libs.versions.toml -> composeBom) ----
    implementation(platform(libs.compose.bom))    // одна строка фиксирует версии всех compose-* ниже
    implementation(libs.compose.material3)        // Material 3: Button, Card, Scaffold, TopAppBar…
    implementation(libs.compose.ui)               // UI-ядро: измерение, отрисовка, модификаторы
    debugImplementation(libs.compose.ui.tooling.preview)  // @Preview в Android Studio (debug-артефакт)
    debugImplementation(libs.compose.ui.tooling)          // debug: размеры/семантика компонуемых элементов
    implementation(libs.compose.foundation)       // Foundation: базовые layout-примитивы (для LazyColumn)
    implementation(libs.compose.runtime)          // Runtime: @Composable, remember, mutableStateOf
    implementation(libs.compose.material.icons.core)  // Иконки Material (кнопка «Выход», список)

    // ---- Kotlinx Serialization JSON: объекты Task <-> JSON-строка (сохранение в файл) ----
    implementation(libs.kotlinx.serialization.json)
}