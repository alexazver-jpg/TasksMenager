// Top-level build file (корневой build-файл проекта).
// Gradle 9.x: в КОРНЕВОМ plugins-блоке не перечисляем kotlin.* (и serialization, ksp, compose) вообще —
// даже с apply false. Причина падений 24–29: «Error resolving plugin [id: 'org.jetbrains.kotlin.android',
// version: '2.0.21'] … already on the classpath with an unknown version» возникает, когда тот же плагин
// объявляется в ДВУХ местах (корневой plugins-блок + app module) ИЛИ каталог-версию плагина Gradle 9
// видит как «уже на classpath», потому что версия плагина приходит И из [plugins] libs.versions.toml,
// И из строки `alias(...)`. Правило, которое делает сборку воспроизводимой:
//  - Версии плагинов объявляются ТОЛЬКО в gradle/libs.versions.toml в [plugins] (единственный источник).
//  - Применяются плагины ТОЛЬКО в app/build.gradle.kts (alias(libs.plugins...)). Никакой плагин,
//    применяемый в модуле, не упоминается в корневом plugins-блоке — в корне только AGP (buildSrc-type,
//    без конфликтующего расширения 'kotlin').
//  - settings.gradle.kts НЕ содержит plugins-блока (иначе тот же «classpath unknown version»).
// Изложенное — в Комментарии.md, раздел «Gradle 9 + плагины: только один источник версии».

plugins {
    // AGP: задачи assembleDebug/assembleRelease, конфигурация android {} и т.д.
    // Версия — [plugins] libs.versions.toml (android-application -> version.ref agp).
    // apply false: объявить версию для модуля app; корневой проект не Android-модуль.
    // ВАЖНО: здесь НЕ должно быть kotlin.android / kotlin.compose / kotlin.serialization / ksp.
    alias(libs.plugins.android.application) apply false
}