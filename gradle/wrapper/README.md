# Gradle wrapper — это маленький скрипт gradlew (и JAR gradle-wrapper.jar), который САМ скачивает
# нужную версию Gradle и запускает её. Зачем он нужен новичку:
#   — без wrapper пришлось бы ставить Gradle руками и угадывать версию;
#   — wrapper гарантирует, что у ВСЕХ разработчиков и на CI (GitHub Actions) одна и та же версия
#     Gradle (8.10.2 — см. gradle/wrapper/gradle-wrapper.properties);
#   — версии библиотек при этом живут отдельно — в gradle/libs.versions.toml (см. Комментарии.md).
#
# Как использовать:
#   ./gradlew assembleDebug   — собрать debug-APK (app/build/outputs/apk/debug/app-debug.apk)
#   ./gradlew --version       — показать версию Gradle (должна быть 8.10.2)
#
# В этом каталоге лежит ТОЛЬКО gradle-wrapper.properties (версия). Сам jar/скрипты обычно генерирует
# Android Studio (`gradle wrapper`), но для учебного проекта достаточно properties: Gradle на CI
# сам найдёт distributionUrl. Если захочешь полный wrapper — выполни `gradle wrapper` локально.

# (см. gradle/wrapper/gradle-wrapper.properties — там одна строка distributionUrl=...)