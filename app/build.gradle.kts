plugins {
    // Gradle 9.3.1 + AGP 9.1.0:
    //  - ОДНА id-строка AGP (версия из TOML [plugins]; alias(libs.plugins…) в plugins{} Gradle 9 ломает
    //    «Unresolved reference 'libs'» — падения 39–57).
    //  - kotlin.* НЕ объявляем в plugins{} (AGP 9.1.0 несёт KGP 2.2.21 на buildscript classpath сам;
    //    явная строка давала «already on classpath unknown version», падения 24–49).
    //  - Compose compiler plugin ОБЯЗАТЕЛЕН при compose=true (ошибка сборки 57 «Starting in Kotlin 2.0,
    //    the Compose Compiler Gradle plugin is required» — AGP не применяет его сам, в отличие от KGP).
    //    Ключ КАТАЛОГА для него добавлен в TOML [plugins]; здесь применяем id с ТОЙ ЖЕ версией, что
    //    AGP несёт (2.2.21), БЕЗ дубля в корне/settings (единственный источник = TOML, применение = app).
    //    (Падения 24–49 были от kotlin.android/compose В КОРНЕ/TOML — здесь и в корне kotlin.android
    //    не объявляется; compose-плагин НЕ даёт конфликтующего расширения 'kotlin', «classpath unknown
    //    version» от него НЕ было — причина была в строке kotlin.android, уже убранной.)
    id("com.android.application") version "9.1.0"
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.21"
}