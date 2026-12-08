// Top-level build file (корневой build-файл проекта).
// Здесь объявляются плагины, которые нужны модулям, — НО с `apply false` (только объявление версии, НЕ применение).
// Версии всех плагинов берутся из gradle/libs.versions.toml — в этом файле нет «магических чисел».
//
// ВАЖНЫЙ УРОК (сборка 24/25 падала «Cannot add extension with name 'kotlin', as there is an extension
// already registered»): в Gradle 9.x плагин org.jetbrains.kotlin.android при `apply false` в КОРНЕВОМ
// build.gradle.kts всё равно регистрирует (регистрирует!) заготовку расширения 'kotlin' на rootProject —
// а затем модуль app применяет его второй раз и получает дубль расширения. Поэтому в КОРНЕВОМ файле
// kotlin.android (и любые другие kotlin-* плагины) НЕ упоминаем вовсе: они объявляются и применяются
// только в app/build.gradle.kts. Здесь — только AGP (он не конфликтует: у него нет расширения 'kotlin').
// Версия kotlin всё равно видна модулю через libs.versions.toml (version catalog), поэтому removing
// alias из корня не теряет версию — каталог подключается в settings.gradle.kts (dependencyResolutionManagement
// не нужен для плагинов; плагины резолвятся через pluginManagement.repositories там же).

plugins {
    // AGP: добавляет задачи assembleDebug/assembleRelease, конфигурацию android {} и т.д.
    // Версия задана в [plugins] libs.versions.toml (ключ android-application -> version.ref agp).
    // apply false: только объявить версию для модуля app (сам корневой проект не Android-модуль).
    alias(libs.plugins.android.application) apply false

    // ПРИМЕЧАНИЕ: kotlin.android / kotlin.compose / serialization / ksp здесь НЕДОЛЖНЫ быть (см. выше).
    // Они применяются в app/build.gradle.kts — причём БЕЗ явной версии (версия из TOML каталога).
}