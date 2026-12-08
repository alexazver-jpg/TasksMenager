// app/build.gradle.kts — сборка Android-приложения (Kotlin + Jetpack Compose, JSON-сохранение).
//
// УРОКИ сборок 24–51 (Gradle 9.3.1 + AGP 9.1.0, ubuntu-latest platform 35):
//  - Плагин kotlin объявлять в app/plugins{} НЕЛЬЗЯ (AGP 9.1.0 несёт KGP 2.2.21 на classpath —
//    явная строка даёт «already on classpath with unknown version», падения 24–49). НЕ объявляем.
//  - Следствие: kotlinOptions{} недоступен (нет KGP-плагина в этом файле) — убираем блок.
//  - `libs` (version catalog) НЕ доступен в блоках `dependencies {}` когда каталог не подключён
//    (Gradle 9: каталог подключается только через `libs.plugins…` в plugins{} ИЛИ через файл
//    gradle/libs.versions.toml + settings dependencyResolutionManagement — есть). НО ошибка
//    «Unresolved reference 'libs'» в dependencies возникает, когда каталог не объявлен как
//    `dependencyResolutionManagement`? нет — он есть. Значит: Gradle 9 требует, чтобы каталог
//    использовался в `plugins{}` хотя бы раз? НЕТ: каталог доступен, если версия каталога (plugin
//    alias) не отключена. В Gradle 9 каталог «отключается» когда у него нет ни одной записи [plugins],
//    используемой в plugins{} — у нас [plugins] TOML содержит только AGP, а в app plugins мы применяем
//    id("com.android.application") (НЕ alias) → каталог libs «нигде не открыт» → Unresolved 'libs'.
//    ЛЕКАРСТВО: добавить в корневой plugins{} хотя бы одну alias-запись (открыть каталог) — но корень
//    не может alias (libs недоступен в корневом buildscript)… Замкнутый круг Gradle 9. Решение:
//    ВЕРНУТЬ в app/plugins{} alias(libs.plugins.android.application) (единственный alias, каталог
//    «откроется» на этапе app, где libs доступен) — а версия AGP в TOML [plugins], дубля classpath нет
//    (у AGP нет конфликта расширения; kotlin-плагин НЕ объявляем нигде — его несёт AGP).

plugins {
    // Единственный alias в проекте — он «открывает» каталог libs для dependencies{} (Gradle 9).
    alias(libs.plugins.android.application)  // AGP 9.1.0 (версия из [plugins] TOML — единственный источник)
    // kotlin.* НЕ объявляем: AGP 9.1.0 уже несёт KGP 2.2.21 на buildscript classpath и применяет его.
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
    // composeOptions: пусто (kotlinCompilerExtensionVersion не ставим — версии диктует BOM).
    // kotlinOptions: убран (нет KGP-плагина в этом файле — AGP применяет его сам; jvmTarget не задан —
    // для учебного minSdk 24 это не критично; при желании добавить после рабочего AGP-kotlin bundle).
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