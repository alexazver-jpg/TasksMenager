package com.example.tasksmenager.ui

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.encodeToString
import java.io.File

/**
 * Модель одной задачи — «данные» приложения.
 *
 * Учебное пояснение новичку:
 * - @Serializable — аннотация Kotlinx Serialization: она включает генерацию кода (через плагин
 *   kotlin-serialization в app/build.gradle.kts), который умеет превращать объект Task в JSON и обратно.
 * - Поля var — изменяемые (можно отметить задачу выполненной прямо в списке).
 * - companion object — «статические» члены: имя файла сохранения и экземпляр Json-настроек.
 *
 * Почему JSON, а не SharedPreferences/Room:
 * - задание прямо требует JSON;
 * - одна строка `Json.encodeToString(list)` сохраняет весь список — идеально для учебного проекта;
 * - Room — это SQLite + генерация кода (KSP), чья версия как раз и обсуждается в Комментарии.md.
 */
@Serializable
data class Task(
    // Текст задачи (то, что вводит пользователь при добавлении строки).
    var text: String,
    // Выполнена ли задача. true — «Задача выполнена», false — «не выполнена / отменено выполнение».
    var done: Boolean = false
) {
    companion object {
        // Имя файла, в который сохраняется список задач. Лежит во внутреннем хранилище приложения
        // (getFilesDir()) — недоступно другим приложениям, не требует разрешений.
        const val FILE_NAME = "tasks.json"

        // Единственный экземпляр Json-настроек. Явно создаём его один раз, а не на каждый вызов:
        //  - ignoreUnknownKeys = true — если в файле появятся лишние поля (например, после обновления
        //    приложения), они не уронят приложение при чтении, а просто проигнорируются;
        //  - prettyPrint = true — файл человекочитаемый (удобно новичку открыть и посмотреть).
        // Ленивая инициализация (by lazy): создаётся при первом обращении, потокобезопасно.
        val JsonFormat: Json by lazy {
            Json {
                ignoreUnknownKeys = true
                prettyPrint = true
                // encodeDefaults = true — сохраняем даже поля со значением по умолчанию (например,
                // done=false), чтобы файл был полным и предсказуемым.
                encodeDefaults = true
            }
        }
    }
}

/**
 * Утилита сохранения списка задач в JSON-файл (внутреннее хранилище приложения).
 *
 * Вызывается при каждом изменении списка (добавили/удалили/переключили «выполнено») —
 * так данные не теряются даже при внезапном закрытии (не только при «Выходе»).
 *
 * @param tasks список задач для сохранения.
 * @param dir каталог приложения (context.filesDir) — приходит из MainActivity/UI, чтобы утилита
 *            не зависела от Android-контекста (легче тестировать и читать).
 */
fun saveTasksToJson(tasks: List<Task>, dir: File) {
    // 1. Превращаем список объектов в JSON-строку (одна строка кода благодаря @Serializable + плагину).
    val jsonString: String = Task.JsonFormat.encodeToString(tasks)
    // 2. Записываем строку в файл. File.writeText — атомарная перезапись (старое содержимое стирается).
    //    Кодировка по умолчанию UTF-8 — поддерживает кириллицу в задачах.
    File(dir, Task.FILE_NAME).writeText(jsonString)
}

/**
 * Утилита восстановления списка задач из JSON-файла при запуске приложения.
 *
 * @param dir каталог приложения (context.filesDir).
 * @return список задач из файла, или пустой список, если файла ещё нет (первый запуск).
 */
fun loadTasksFromJson(dir: File): List<Task> {
    val file = File(dir, Task.FILE_NAME)
    // Если файла нет (первый запуск) — возвращаем пустой список, приложение стартует «чистым».
    if (!file.exists()) return emptyList()
    return try {
        // Декодируем JSON-строку обратно в List<Task>. Тип <Task> указан явно — компилятор проверит.
        Task.JsonFormat.decodeFromString<List<Task>>(file.readText())
    } catch (e: Exception) {
        // Если файл испорчен (руками поправили с ошибкой) — не роняем приложение, а начинаем с пустого списка.
        // В учебном проекте это разумнее, чем показывать краш-экран.
        emptyList()
    }
}