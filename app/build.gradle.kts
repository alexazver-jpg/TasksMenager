// app/build.gradle.kts — сборка Android-приложения (Kotlin + Jetpack Compose + JSON).
// РАБОЧАЯ СВЯЗКА (после 59 падений диагностики): AGP 9.1.0 ↔ Gradle 9.3.1 (wrapper) ↔ compileSdk 35
// (платформа android-35 предустановлена в образе раннера ubuntu-26.04; android-37 в SDK-канале
// образа НЕТ — «Failed to find package 'platforms;android-37'», потому compileSdk=35, не 37) ↔
// Kotlin 2.2.21 (версия на buildscript-classpath AGP 9.1.0 — явная строка в plugins{} = «already
// classpath unknown version»).
// УРОКИ:
//  - plugins{} модуля: только id() с версиями. НЕ alias(libs.plugins…) (Gradle 9: libs недоступен в
//    plugins{} → «Unresolved reference 'libs'»). Kotlin-плагин НЕ объявляем (AGP 9.1.0 несёт KGP сам).
//    Compose compiler plugin ОБЯЗАТЕЛЕН при compose=true («Compose Compiler Gradle plugin is required»).
//    Корень/settings: только AGP, без kotlin.*; settings без plugins{}.
//  - Зависимости: ЯВНЫМИ координатами (не libs.x — исключили каталог из уравнения после того, как
//    BOM-платформа не дотянула material3 на CI). material3 — явная версия 1.4.0 (наличие темы
//    Theme.Material3.Light.NoActionBar в AAR подтверждено; без явной версии BOM не дал её в debug).

plugins {
    id("com.android.application") version "9.1.0"
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.21"
}

android {
    namespace = "com.example.tasksmenager"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.tasksmenager"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release { isMinifyEnabled = false; proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro") }
        debug { applicationIdSuffix = ".debug" }
    }

    buildFeatures { compose = true }
    sourceSets["main"].java.srcDirs("src/main/java")
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.6")
    implementation("androidx.activity:activity-compose:1.9.2")

    // BOM задаёт версии compose-ui/foundation/runtime/icons — НЕ material3 (в BOM 2026.09 material3
    // не управляется). Поэтому material3 — отдельной строкой с версией 1.4.0.
    implementation(platform("androidx.compose:compose-bom:2026.09.00"))
    implementation("androidx.compose.material3:material3-android:1.4.0")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview",)
    debugImplementation("androidx.compose.ui:ui-tooling")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.runtime:runtime")
    implementation("androidx.compose.material:material-icons-core")

    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
}