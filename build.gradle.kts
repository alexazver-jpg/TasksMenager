// Корневой build-файл проекта (build.gradle.kts).
// Gradle 9: в корневом `plugins {}` НЕЛЬЗЯ использовать `alias(libs.plugins…)` — каталог `libs`
// недоступен в корневом buildscript (версии каталога резолвятся позже), это даёт «Unresolved reference
// 'libs'» (падение сборки 39). Корень объявляет плагины СТАРЫМ способом — id(…) version … apply false,
// без version catalog вообще. Это НЕ дубль версии (version catalog не используется в корне), поэтому
// правило «один источник версии» (settings.registry для kotlin / app для apply) соблюдается.
// ВАЖНО: здесь НЕ объявляем kotlin.* / compose / serialization / ksp — только AGP (у него нет
// конфликтующего расширения 'kotlin'); их версии объявлены в settings.gradle.kts plugins{... apply false}.

plugins {
    // AGP: добавляет задачи assembleDebug/assembleRelease, конфигурацию android {} и т.д.
    // Версия 9.1.0 (совместима с Gradle 9.3.1, compileSdk 35, BOM 2026.09). apply false — объявить
    // версию для модуля app; корневой проект не Android-модуль и этот плагин тут не применяется.
    id("com.android.application") version "9.1.0" apply false
    // kotlin.android / compose / serialization / ksp здесь намеренно НЕТ (см. комментарий выше и в settings).
}