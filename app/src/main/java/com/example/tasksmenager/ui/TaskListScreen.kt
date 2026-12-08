package com.example.tasksmenager.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

/**
 * Экран СПИСКА задач — главный экран приложения (открывается при запуске).
 *
 * Состояние (что помнит экран):
 * - tasks: List<Task> — текущий список задач (загружается из JSON при первом показе);
 * - newText: String — текст, который пользователь вводит в поле «новая задача»;
 * - selectedTask: Task? — если не null, поверх списка открыта форма этой задачи (см. TaskDetailScreen).
 *
 * При ЛЮБОМ изменении списка (добавили/удалили/переключили done) сразу вызываем saveTasksToJson(dir) —
 * поэтому данные «сохраняются при выходе» (и вообще при любом закрытии, даже аварийном).
 */
@Composable
fun TaskListScreen(modifier: Modifier = Modifier) {
    // --- Состояние экрана (Compose: remember + mutableStateOf = «перерисуй при изменении») ---
    // remember — «запомни между перерисовками»; mutableStateOf — «обёртка, за которой Compose следит».
    // Когда tasks меняется (через .add/.remove или task.done = ...), Compose сам перерисовывает список.
    var tasks by remember { mutableStateOf(emptyList<Task>()) }
    // Текст новой задачи (поле ввода над списком). Не часть Task — это «черновик», пока не нажали «+».
    var newText by remember { mutableStateOf("") }
    // Какая задача открыта в форме. null — форма закрыта (виден только список).
    var selectedTask by remember { mutableStateOf<Task?>(null) }

    // Каталог файлов приложения (внутреннее хранилище). LocalContext — «контекст» текущего Compose-дерева.
    // ВАЖНО: НЕ используем LocalContext для сохранения в цикле — только здесь, один раз при первом показе.
    val context = LocalContext.current
    val filesDir = context.filesDir

    // --- Загрузка при первом запуске (эффект «один раз при создании экрана») ---
    // LaunchedEffect(Unit) — «запусти один раз при первом показе». Unit — ключ, который никогда не меняется.
    // Для учебного проекта делаем проще: загружаем прямо в remember-блоке через if (первый раз).
    // (Продвинутый вариант — LaunchedEffect, но здесь логика прозрачнее без него.)
    // Загружаем данные из JSON-файла во внутреннее хранилище при старте.
    if (tasks.isEmpty() && selectedTask == null) {
        // Первый показ экрана: восстанавливаем сохранённые задачи (если файла нет — вернётся пустой список).
        // filesDir — это уже File (каталог внутреннего хранилища), loadTasksFromJson ждёт именно File.
        tasks = loadTasksFromJson(filesDir)
    }

    // --- Разметка экрана (Scaffold = «каркас» Material 3: верхняя панель + тело + плавающая кнопка) ---
    Scaffold(
        // Верхняя панель с заголовком и кнопкой «Выход» справа.
        topBar = {
            TopAppBar(
                title = { Text("Задачи", style = MaterialTheme.typography.titleLarge) },
                actions = {
                    // Кнопка «Выход» в верхнем баре: вызывает finish() у MainActivity -> приложение закрывается.
                    IconButton(onClick = {
                        // finish() закрывает Activity (и всё приложение, т.к. Activity одна).
                        // MainActivity хранит ссылку на себя через companion (см. ниже) — просто вызываем finish.
                        (context as? MainActivity)?.finish()
                    }) {
                        Icon(Icons.Default.ExitToApp, contentDescription = "Выход из приложения")
                    }
                }
            )
        },
        // Плавающая кнопка «+» (внизу справа) — добавляет новую задачу из newText.
        floatingActionButton = {
            FloatingActionButton(onClick = {
                val trimmed = newText.trim()
                if (trimmed.isNotEmpty()) {
                    // Создаём новую задачу (done=false по умолчанию) и добавляем в конец списка.
                    val newTask = Task(text = trimmed, done = false)
                    // Обновляем состояние: Compose перерисует LazyColumn с новым элементом.
                    tasks = tasks + newTask
                    // Сразу сохраняем в JSON (данные не потеряются даже при краше).
                    saveTasksToJson(tasks, filesDir)
                    // Очищаем поле ввода для следующей задачи.
                    newText = ""
                }
            }) {
                Icon(Icons.Default.Add, contentDescription = "Добавить задачу")
            }
        }
    ) { innerPadding ->
        // Тело экрана: Column (вертикальный стек) — поле ввода + список задач.
        Column(
            modifier = modifier
                .fillMaxSize()           // занять весь экран (пришло от MainActivity)
                .padding(innerPadding)   // отступ под верхнюю панель (Scaffold сам считает)
                .padding(16.dp),         // поля по краям
            verticalArrangement = Arrangement.spacedBy(8.dp) // расстояние между элементами 8dp
        ) {
            // --- Поле ввода новой задачи ---
            OutlinedTextField(
                value = newText,                     // текущее значение (состояние newText)
                onValueChange = { newText = it },    // при каждом вводе обновляем состояние -> перерисовка
                label = { Text("Новая задача") },    // подпись-плейсхолдер
                singleLine = true,                   // одна строка (не многострочное поле)
                modifier = Modifier.fillMaxWidth()   // растянуть на всю ширину колонки
            )

            // --- Прокручиваемый список задач (LazyColumn = «RecyclerView для Compose») ---
            // LazyColumn отрисовывает ТОЛЬКО видимые элементы — даже список из 1000 задач не тормозит.
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),   // занять всё оставшееся место (поле ввода — сверху, список — остальное)
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // items(...) — «для каждой задачи в списке нарисуй карточку». Diffing — автоматический:
                // Compose сам перерисует только изменившуюся карточку.
                items(tasks, key = { task -> task.text.hashCode() + task.done.hashCode() }) { task ->
                    // Карточка одной задачи. Нажатие открывает форму (TaskDetailScreen) с описанием.
                    Card(
                        onClick = { selectedTask = task },  // клик по строке -> открыть форму этой задачи
                        modifier = Modifier.fillMaxWidth(),
                        // Цвет карточки зависит от статуса: выполненные — сероватые, активные — обычные.
                        colors = CardDefaults.cardColors(
                            containerColor = if (task.done) MaterialTheme.colorScheme.surfaceVariant
                            else MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween // текст слева, кнопка справа
                        ) {
                            // Текст задачи + статус «выполнено/не выполнено» под ним.
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = task.text,
                                    style = MaterialTheme.typography.bodyLarge,
                                    // Зачёркнутый текст, если задача выполнена (наглядно для новичка).
                                    textDecoration = if (task.done) androidx.compose.ui.text.style.TextDecoration.LineThrough
                                    else androidx.compose.ui.text.style.TextDecoration.None
                                )
                                Text(
                                    text = if (task.done) "Выполнена" else "Не выполнена",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                            // Кнопка удаления (корзина) — справа от текста.
                            IconButton(onClick = {
                                // Удаляем задачу из списка по содержимому (== по всем полям — data class).
                                tasks = tasks - task
                                // Сразу сохраняем: удаление тоже не должно теряться.
                                saveTasksToJson(tasks, filesDir)
                            }) {
                                Icon(Icons.Default.Delete, contentDescription = "Удалить задачу")
                            }
                        }
                    }
                }
            }
        }
    }

    // --- Форма задачи (поверх списка), если пользователь нажал на строку ---
    // Если selectedTask != null — рисуем диалог-форму поверх списка (см. TaskDetailScreen.kt).
    // Форма редактирует ту же самую задачу (ссылка на объект в списке), поэтому изменения «Ок»
    // применяются сразу к tasks — и кнопка «Задача выполнена» переключает done в списке.
    selectedTask?.let { task ->
        TaskDetailScreen(
            task = task,
            // «Ок» — просто закрыть форму (изменения уже применены к task, т.к. это ссылка).
            onOk = { selectedTask = null },
            // «Задача выполнена» — отметить done=true, сохранить, закрыть форму.
            onDone = {
                task.done = true
                saveTasksToJson(tasks, filesDir)
                selectedTask = null
            },
            // «Отмена выполнения» — отметить done=false, сохранить, закрыть форму.
            onUndoDone = {
                task.done = false
                saveTasksToJson(tasks, filesDir)
                selectedTask = null
            },
            // Крестик/«Назад» — закрыть форму без изменений (состояние задачи не трогаем).
            onDismiss = { selectedTask = null }
        )
    }
}