# TasksMenager — учебный менеджер задач для Android (Kotlin + Jetpack Compose)

Простое приложение-список задач для обучения Android-разработке.

- Прокручиваемый список задач (LazyColumn).
- Добавление новой строки (поле ввода + плавающая кнопка «+»).
- Удаление строки (кнопка-корзина у каждой задачи).
- Клик по строке — форма с описанием задачи и кнопками «Ок», «Задача выполнена», «Отмена выполнения».
- Все данные сохраняются в JSON (`tasks.json` во внутреннем хранилище) при каждом изменении и
  восстанавливаются при запуске.
- Кнопка «Выход» (в верхней панели) закрывает приложение.

## Требования
- Android Studio (или командная строка: JDK 17 + Android SDK cmdline-tools).
- Gradle 9.3.1 (wrapper — см. gradle/wrapper/gradle-wrapper.properties; единственное место, где версия Gradle вообще может жить: wrapper качает Gradle до чтения любого каталога версий).
- Связка, проверенная зелёным CI (run 48497731802, коммит 2c8919a): AGP 9.1.0 ↔ Gradle 9.3.1 ↔ compileSdk/targetSdk 37 ↔ Kotlin 2.2.21 (compose-плагин) ↔ Compose BOM 2026.09.00.
- Версии — явными строками в `app/build.gradle.kts` (AGP 9.1.0 и compose-плагин 2.2.21 в `plugins{}`, BOM 2026.09.00 и material3 1.4.0 в зависимостях). Каталог `gradle/libs.versions.toml` задекларирован, но в сборке НЕ подключён: в Gradle 9 `alias(libs.plugins…)` недоступен в `plugins{}` («Unresolved reference 'libs'»). Числа в TOML приведены к фактическим — на сборку каталог не влияет (это доказывает зелёный прогон).

## Как собрать APK
```
# из корня проекта:
gradlew assembleDebug
# результат: app/build/outputs/apk/debug/app-debug.apk
```

### Собрать через GitHub Actions (без локального SDK)
1. Запушить ветку в репозиторий — workflow `.github/workflows/build.yml` запустится сам.
2. В репозитории: вкладка «Actions» → последняя сборка → внизу блок «Artifacts» → скачать APK.
3. Release-артефакт — `app-release-unsigned.apk` (не подписан; для установки подпишите, см. ниже).

### Подписать APK (для установки на телефон)
```
apksigner sign --ks my-release-key.keystore app-release-unsigned.apk
```
(Для учебной отладки достаточно `app-debug.apk` — он подписан debug-ключом, ставится сразу.)

## Структура (кратко)
- `app/src/main/java/com/example/tasksmenager/MainActivity.kt` — вход, кнопка «Выход» = finish().
- `ui/Task.kt` — модель задачи + JSON-сохранение/загрузка (Kotlinx Serialization).
- `ui/TaskListScreen.kt` — список, добавление, удаление.
- `ui/TaskDetailScreen.kt` — форма задачи (три кнопки по заданию).
- `app/build.gradle.kts` — сборка (все версии явными строками: AGP 9.1.0, compose-плагин 2.2.21, compileSdk/targetSdk 37, BOM 2026.09.00, material3 1.4.0, serialization 1.7.3); `gradle/libs.versions.toml` — каталог версий (задекларирован, не подключён — см. Комментарии.md).
- `Комментарии.md` — почему выбраны версии Gradle/AGP/Compose/KSP.
- `Handoff` — передача проекта (где что, как собрать, статус).

## Примечания
- compose-compiler НЕ задаётся руками и НЕ «диктуется BOM»: в AGP 9 его приносит плагин `org.jetbrains.kotlin.plugin.compose` 2.2.21 (обязателен при `buildFeatures.compose=true`; без него «Compose Compiler Gradle plugin is required»). Блока `composeOptions` в app/build.gradle.kts намеренно нет.
- KSP задекларирован в `gradle/libs.versions.toml` (2.0.21-1.0.27 — согласован с Kotlin 2.0.21 из каталога, НЕ с фактическим Kotlin 2.2.21), но нигде не `apply` — генерации кода в проекте нет (ручной учебный код). При подключении Room версию KSP надо согласовать с фактическим Kotlin 2.2.21 заново.
- Токен GitHub лежит в `.github-token` и добавлен в `.gitignore` — в репозиторий не попадёт.