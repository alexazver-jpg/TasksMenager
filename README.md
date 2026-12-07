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
- Gradle 8.10.2 (wrapper — см. gradle/wrapper/gradle-wrapper.properties).
- Версии всех библиотек — в одном файле `gradle/libs.versions.toml` (Compose BOM 2026.09.00).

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
- `app/build.gradle.kts` — сборка; `gradle/libs.versions.toml` — все версии.
- `Комментарии.md` — почему выбраны версии Gradle/AGP/Compose/KSP.
- `Handoff` — передача проекта (где что, как собрать, статус).

## Примечания
- Версия compose-compiler НЕ задаётся руками — её диктует Compose BOM (см. Комментарии.md).
- KSP задекларирован в TOML, но не подключён — в проекте нет генерации кода (ручной учебный код).
- Токен GitHub лежит в `.github-token` и добавлен в `.gitignore` — в репозиторий не попадёт.