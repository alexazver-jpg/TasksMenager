// Файл настройки проекта (settings.gradle.kts). Один на весь проект: репозитории плагинов,
// репозитории библиотек, имя проекта, список модулей.
//
// ВАЖНО (урок падений 24–34 «…already on the classpath with an unknown version» при Gradle 9.x):
// Gradle 9 требует, чтобы плагин с версией был ОБЪЯВЛЕН ровно в одном месте «реестра» (settings или
// корневой build.gradle.kts с apply false), а ПРИМЕНЯЛСЯ в модуле БЕЗ версии (alias). Если версия
// указана ТОЛЬКО в app (id(...) version) и нигде в реестре — Gradle считает, что плагин уже лежит на
// classpath «без версии» (его тянет AGP/окружение), и падает «compatibility cannot be checked».
// Официальный паттерн Gradle 9: реестр (settings.plugins { … apply false }) + применение в модуле
// (alias(libs.plugins…) БЕЗ явной версии). Так делаем. Исключений (kotlin.* в корневом build-файле)
// быть не должно — его убрали (коммит «one source of version»).

pluginManagement {
    // Репозитории, где Gradle ищет плагины (AGP, Kotlin, KSP и т.д.).
    repositories {
        google()           // AGP, AndroidX, Compose BOM
        mavenCentral()     // Kotlin, kotlinx.serialization
        gradlePluginPortal()  // портал плагинов Gradle (KSP и пр.)
    }

    // РЕЕСТР ВЕРСИЙ ПЛАГИНОВ (единственный источник помимо TOML [plugins]).
    // apply false: объявить версию для модуля app; НЕ применять здесь (применение — в app/build.gradle.kts).
    // Здесь — ВСЕ плагины, которые потом применяются в app (включая kotlin.*), кроме AGP (AGP объявлен и
    // в корневом build.gradle.kts — у него нет конфликтующего расширения, поэтому можно в обоих местах).
    plugins {
        id("org.jetbrains.kotlin.android") version "2.0.21" apply false
        id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" apply false
        id("org.jetbrains.kotlin.plugin.serialization") version "2.0.21" apply false
        // KSP: версия 2.0.21-1.0.27 задекларирована (обучение), но НЕ применяется (нет генерации кода).
        // Не объявляем здесь намеренно: apply false для KSP только добавил бы плагин без применения.
    }
}

dependencyResolutionManagement {
    // Где Gradle ищет библиотеки из libs.versions.toml.
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

// Корневой файл проекта (settings-файл) — один на весь проект.
rootProject.name = "TasksMenager"
include(":app")  // единственный модуль приложения — каталог app/