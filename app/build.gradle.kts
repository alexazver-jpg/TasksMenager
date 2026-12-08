// app/build.gradle.kts — сборка Android-приложения (Kotlin + Jetpack Compose + JSON-сохранение задач).
// РАБОЧАЯ связка: AGP 9.1.0 ↔ Gradle 9.3.1 (wrapper) ↔ compileSdk 37 (BOM 2026.09 нужна платформа 37,
// её ставит workflow: sdkmanager "platforms;android-37" "build-tools;37.0.0"; на 35 падал
// checkDebugAarMetadata «requires libraries … compile against version 37 or later») ↔ Kotlin 2.2.21
// (версия, которую AGP 9.1.0 несёт на buildscript-classpath — иначе «already classpath unknown version»).
// УРОКИ сборок 24–59:
//  - plugins{} модуля: ТОЛЬКО id() (НЕ alias(libs.plugins…) — в Gradle 9 libs недоступен в plugins{}:
//    «Unresolved reference 'libs'», падения 39–57). Kotlin-плагин НЕ объявляем — AGP 9.1.0 несёт KGP
//    2.2.21 сам (явная строка = дубль classpath, падения 24–49). Compose compiler plugin ОБЯЗАТЕЛЕН
//    при compose=true (иначе «Compose Compiler Gradle plugin is required», сборка 57).
//  - Корень и settings: только AGP, без kotlin.*; settings без plugins{}.

plugins {
    id("com.android.application") version "9.1.0"
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.21"
}

android {
    namespace = "com.example.tasksmenager"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.tasksmenager"
        minSdk = 24
        targetSdk = 37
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

    implementation(platform("androidx.compose:compose-bom:2026.09.00"))
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui")
    debugImplementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.runtime:runtime")
    implementation("androidx.compose.material:material-icons-core")

    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
}