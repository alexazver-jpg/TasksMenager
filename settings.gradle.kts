// Файл настройки проекта (settings.gradle.kts): репозитории плагинов и библиотек, имя проекта, модули.
//
// ПРАВИЛО Gradle 9 (урок сборок 24–43 «…already on the classpath with an unknown version»):
//  - Реестр версий плагинов живёт ОДИН раз — в [plugins] libs.versions.toml (версия каталога).
//  - settings.gradle.kts НЕ содержит блока plugins {} (иначе — второй реестр/дубль classpath).
//  - app/build.gradle.kts ПРИМЕНЯЕТ плагины через alias(libs.plugins…) БЕЗ явной version
//    (версия приходит из каталога — один источник; «classpath unknown version» не возникает).
//  - Корневой build.gradle.kts объявляет только AGP (id … version … apply false) — у AGP нет
//    конфликтующего расширения 'kotlin'; kotlin.* в корне нет совсем.

pluginManagement {
    // Репозитории, где Gradle ищет плагины (AGP, Kotlin, KSP и т.д.).
    repositories {
        google()           // AGP, AndroidX, Compose BOM
        mavenCentral()     // Kotlin, kotlinx.serialization
        gradlePluginPortal()  // портал плагинов Gradle (KSP и пр.)
    }
}

dependencyResolutionManagement {
    // Где Gradle ищет библиотеки, перечисленные в libs.versions.toml.
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

// Корневой файл проекта (settings-файл) — один на весь проект.
rootProject.name = "TasksMenager"
include(":app")  // единственный модуль приложения — каталог app/