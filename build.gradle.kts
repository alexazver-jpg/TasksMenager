// Корневой build-файл проекта. В Gradle 8.10.2 (wrapper) каталог libs доступен через alias —
// поэтому объявляем плагины в корне `apply false` через alias (версии — единственный источник TOML).
// (В Gradle 9 это падало «Unresolved reference 'libs'» в корневом buildscript — поэтому откатились
// на Gradle 8.10.2, где alias работает везде.)
plugins {
    alias(libs.plugins.android.application) apply false   // AGP 8.7.3
    alias(libs.plugins.kotlin.android) apply false      // Kotlin 2.0.21
    alias(libs.plugins.kotlin.compose) apply false      // Compose compiler plugin
    alias(libs.plugins.kotlin.serialization) apply false
    // KSP: не применяется (нет генерации кода).
}