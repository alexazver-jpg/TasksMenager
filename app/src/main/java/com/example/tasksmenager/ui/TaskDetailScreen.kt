package com.example.tasksmenager.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Форма одной задачи — открывается при нажатии на строку в списке.
 *
 * Учебное пояснение новичку:
 * - Это НЕ отдельный экран (Activity), а «диалог» поверх списка — проще и для обучения, и для кода.
 * - Форма редактирует ТОТ ЖЕ объект Task (ссылку из списка), поэтому изменения применяются сразу:
 *   не надо «передавать обратно результат» — Kotlin передаёт объект по ссылке.
 * - Три кнопки (задание требует именно эти три):
 *     «Ок»               — закрыть форму (изменения текста уже в task.text);
 *     «Задача выполнена» — поставить done = true и сохранить в JSON;
 *     «Отмена выполнения»— поставить done = false и сохранить в JSON.
 *
 * @param task задача, которую показываем/редактируем (ссылка на объект из списка).
 * @param onOk лямбда «нажали Ок» — форма закрывается (вызывающий код обнуляет selectedTask).
 * @param onDone лямбда «нажали Задача выполнена».
 * @param onUndoDone лямбда «нажали Отмена выполнения».
 * @param onDismiss лямбда «закрыть без действий» (крестик/клик вне диалога/Назад).
 */
@Composable
fun TaskDetailScreen(
    task: Task,
    onOk: () -> Unit,
    onDone: () -> Unit,
    onUndoDone: () -> Unit,
    onDismiss: () -> Unit
) {
    // AlertDialog — стандартное модальное окно Material 3. Блокирует список под ним до закрытия.
    AlertDialog(
        onDismissRequest = onDismiss,  // что делать при «клик мимо» / кнопке «Назад»: просто закрыть
        title = { Text("Задача") },    // заголовок диалога
        text = {
            // Тело диалога: описание задачи (текст) + три кнопки. Column — вертикальный стек.
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())  // если текста много — прокручивается
                    .padding(vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Текстовое описание задачи (то, что вводили при добавлении).
                Text(
                    text = task.text,
                    style = MaterialTheme.typography.bodyLarge
                )
                // Строка статуса «Выполнена / Не выполнена» — чтобы было видно текущее состояние.
                Text(
                    text = if (task.done) "Статус: выполнена" else "Статус: не выполнена",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary
                )

                // --- Три кнопки (задание требует именно эти три) ---
                // Row — горизонтальный ряд. Кнопки в ряд, чтобы не занимать много места.
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // 1) «Ок» — закрыть форму. Основная (выделенная) кнопка.
                    Button(
                        onClick = onOk,
                        modifier = Modifier.weight(1f)  // занять равную часть ширины ряда
                    ) {
                        Text("Ок")
                    }
                    // 2) «Задача выполнена» — отметить выполнение. Стиль «заливной тонированный» (не главный).
                    FilledTonalButton(
                        onClick = onDone,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Задача выполнена")
                    }
                    // 3) «Отмена выполнения» — снять отметку. Обычная контурная кнопка.
                    OutlinedButton(
                        onClick = onUndoDone,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Отмена выполнения")
                    }
                }
            }
        },
        // Нижние кнопки диалога (стандартный шаблон AlertDialog): «Закрыть» справа, «Назад» слева.
        confirmButton = {
            // Кнопка «Закрыть» внизу — дублирует «Ок» из тела (привычнее пользователю и по гайдлайнам).
            TextButton(onClick = onOk) { Text("Закрыть") }
        },
        dismissButton = {
            // Кнопка «Назад/Отмена» внизу — просто закрывает форму (done не трогаем).
            TextButton(onClick = onDismiss) { Text("Назад") }
        }
    )
}