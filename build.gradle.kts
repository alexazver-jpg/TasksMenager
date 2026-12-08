plugins {
    // Корень: только AGP (id apply false). Kotlin.* в корне НЕТ (AGP9 несёт KGP на classpath сам;
    // объявление в корне = дубль «unknown version» в Gradle 9). Версия AGP — TOML [plugins].
    id("com.android.application") version "9.1.0" apply false
}