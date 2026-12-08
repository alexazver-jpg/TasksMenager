package com.example.tasksmenager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.tasksmenager.ui.TasksMenagerApp

/**
 * Точка входа приложения. Это ЕДИНСТВЕННАЯ Activity — весь UI дальше строится в Compose-функциях.
 *
 * Что здесь происходит новичку:
 * 1. onCreate — первый жизненный цикл Activity (создание экрана).
 * 2. setContent { ... } — говорит Activity: «внутри экрана рисуй Compose UI, который вернёт TasksMenagerApp()».
 * 3. Compose сам перерисовывает интерфейс при изменении состояния (см. ui/TaskListScreen.kt).
 *
 * Кнопка «Выход» живёт НЕ здесь, а в TaskListScreen (там есть контекст, чтобы вызвать finish()).
 * Здесь Activity только запускает UI. Это осознанное разделение: UI знает, как закрыться,
 * а Activity — как стартовать.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // setContent — мост между классической Activity и Compose.
        // Всё, что внутри лямбды, — Compose-дерево (описание экрана), а НЕ императивный код отрисовки.
        setContent {
            TasksMenagerApp(modifier = Modifier.fillMaxSize())
        }
    }
}