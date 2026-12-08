plugins {
    // Gradle 9.3.1 + AGP 9.1.0: в plugins{} модуля НЕ alias(libs.plugins…) — каталог libs
    // недоступен на этапе plugins-блока Gradle 9 («Unresolved reference 'libs'», падения 39–57),
    // и НЕ id kotlin.* — AGP 9.1.0 несёт KGP 2.2.21 на buildscript-classpath сам; явная строка
    // давала «already on classpath with unknown version» (падения 24–49). Одна строка — AGP,
    // версия из TOML [plugins] (единственный источник). Kotlin-плагин НЕ объявляем нигде.
    id("com.android.application") version "9.1.0"
}