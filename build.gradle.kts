// Top-level build file (корневой build-файл проекта).
// Здесь подключаются плагины, которые нужны ВСЕМ модулям (AGP, Kotlin, Compose, Serialization).
// Версии всех плагинов берутся из gradle/libs.versions.toml — в этом файле нет «магических чисел».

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

    // KSP (Kotlin Symbol Processing) — генератор кода. В этом проекте не генерируем код,
    // но плагин задекларирован, чтобы версия KSP была зафиксирована в TOML (см. Комментарии.md).
    alias(libs.plugins.ksp.plugin) apply false
}