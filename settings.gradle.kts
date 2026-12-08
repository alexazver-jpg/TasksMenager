// Файл настройки проекта (settings.gradle.kts): репозитории плагинов/библиотек, имя проекта, модули.
// ПРАВИЛО Gradle 9 (урок падений 24–44): версии плагинов объявляются ОДИН раз — в [plugins]
// libs.versions.toml (каталог), а применяются в app/build.gradle.kts через id("…") version "…" (НЕ alias).
// settings НЕ содержит блока plugins {} — его наличие даёт двойную регистрацию (та же «classpath
// unknown version» с kotlin). Корневой build.gradle.kts объявляет только AGP (id … apply false).

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "TasksMenager"
include(":app")