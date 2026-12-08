package com.example.tasksmenager.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Корневой компонуемый элемент всего приложения.
 *
 * Разделение ответственности (важно для новичка):
 * - Task.kt — ДАННЫЕ (модель одной задачи) + JSON-сериализация (сохранение/восстановление).
 * - TaskListScreen.kt — СПИСОК задач (отображение, добавление, удаление, кнопка «Выход»).
 * - TaskDetailScreen.kt — ФОРМА одной задачи (описание, кнопки «Ок», «Задача выполнена», «Отмена выполнения»).
 *
 * @param modifier модификатор от родителя (MainActivity передаёт fillMaxSize — растянуть на весь экран).
 */
@Composable
fun TasksMenagerApp(modifier: Modifier = Modifier) {
    // В учебном приложении один экран-список, который при нажатии на строку открывает форму.
    // Вся логика (состояние, сохранение в JSON) живёт в TaskListScreen — в одном месте, чтобы было легко читать.
    TaskListScreen(modifier = modifier)
}