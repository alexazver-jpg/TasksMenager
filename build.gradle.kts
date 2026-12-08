// Top-level build file (корневой build-файл проекта).
// Здесь подключаются плагины, которые нужны ВСЕМ модулям (AGP, Kotlin, Compose, Serialization).
// Версии всех плагинов берутся из gradle/libs.versions.toml — в этом файле нет «магических чисел».
//
// ВАЖНО ПРО ДУБЛИ (урок после падения сборки 24 «Cannot add extension with name 'kotlin'...»):
//  - Плагин 'org.jetbrains.kotlin.android' объявляется ОДИН раз на корневой проект (pluginManagement /
//    plugins block). Если его же применить в settings.gradle.kts через `plugins { id("org.jetbrains.kotlin.android") }`,
//    Gradle 9.3 + Kotlin 2.0 регистрирует расширение 'kotlin' дважды и падает на самом старте.
//  - Поэтому: НИКАКИХ plugin-блоков в settings.gradle.kts. Версии — только в libs.versions.toml,
//    применение — только в app/build.gradle.kts (и корни — здесь, с apply false).

plugins {
    // Плагин AGP: добавляет задачи assembleDebug/assembleRelease, конфигурацию android {} и т.д.
    // Версия задана в [plugins] libs.versions.toml (ключ android-application -> version.ref agp).
    alias(libs.plugins.android.application) apply false

    // Kotlin Android: даёт поддержку языка Kotlin в Android-модуле (apply false — включаем в модуле app).
    alias(libs.plugins.kotlin.android) apply false

    // Compose compiler plugin: обрабатывает @Composable-функции. Версия приходит из Compose BOM,
    // поэтому здесь только включаем плагин — без ручной версии (иначе конфликт с BOM).
    alias(libs.plugins.kotlin.compose) apply false

    // Kotlin Serialization: даёт @Serializable и Json { ... } для сохранения задач в JSON.
    alias(libs.plugins.kotlin.serialization) apply false

    // KSP (Kotlin Symbol Processing) — генератор кода. В этом проекте не генерируем код (код пишем
    // руками: JSON через @Serializable писал человек, а не процессор), поэтому KSP нигде не apply.
    // Версия задекларирована в TOML и объяснена в Комментарии.md (задача требует «объясни версии KSP»).
    alias(libs.plugins.ksp.plugin) apply false
}