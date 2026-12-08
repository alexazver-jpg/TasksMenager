// Top-level build file (корневой build-файл проекта).
// В Gradle 9.x КОРНЕВОЙ `plugins {}` блок НЕ должен объявлять kotlin.* плагины ВООБЩЕ (даже apply false):
// это кладёт их «на classpath с неизвестной версией», и тогда модуль app не может применить их с
// каталог-версией («The request for this plugin could not be satisfied because the plugin is already
// on the classpath with an unknown version» — сборки 24–27 падали именно на этом). Поэтому здесь
// ТОЛЬКО AGP (у него нет конфликта расширения 'kotlin'), а версии Kotlin/Compose/Serialization/KSP
// объявлены в gradle/libs.versions.toml (раздел [plugins]) и применяются в app/build.gradle.kts.
// Версии плагинов нигде в этом файле руками не пишутся — только каталог.

plugins {
    // AGP: добавляет задачи assembleDebug/assembleRelease, конфигурацию android {} и т.д.
    // Версия задана в [plugins] libs.versions.toml (ключ android-application -> version.ref agp).
    // apply false: только объявить версию для модуля app (сам корневой проект не Android-модуль).
    // Это единственный плагин, который безопасно объявлять в корне (нет расширения 'kotlin').
    alias(libs.plugins.android.application) apply false
}