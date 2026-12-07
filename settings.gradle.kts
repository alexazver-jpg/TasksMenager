// Файл настройки Groovy/Gradle (не путать с build.gradle.kts — это «старый» формат для настроек).
// Он почти пустой: всё управление версиями в libs.versions.toml, а плагины — в корневом build.gradle.kts.
// Оставлен для совместимости со старыми версиями Android Studio (они ищут этот файл).

pluginManagement {
    // Репозитории, где Gradle ищет плагины (AGP, Kotlin, KSP и т.д.).
    repositories {
        google()  // репозиторий Google (AGP, AndroidX, Compose BOM)
        mavenCentral()  // центральный репозиторий (Kotlin, kotlinx.serialization)
        gradlePluginPortal()  // портал плагинов Gradle (нужен для некоторых плагинов)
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