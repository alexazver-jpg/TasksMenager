package com.example.tasksmenager

import android.app.Activity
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
 * 3. Дальше Compose сам перерисовывает интерфейс при изменении состояния (см. ui/TasksMenagerApp.kt).
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // setContent — мост между классической Activity и Compose.
        // Всё, что внутри лямбды, — Compose-дерево (описание экрана), а НЕ императивный код отрисовки.
        setContent {
            // Modifier.fillMaxSize() — растянуть корневой контейнер на весь экран.
            TasksMenagerApp(modifier = Modifier.fillMaxSize())
        }
    }

    /**
     * Кнопка «Выход» вызывает finish() — Activity закрывается, пользователь возвращается в лаунчер.
     * Это обычный «выход» для Android-приложений (в отличие от System.exit(0), который тут не нужен).
     */
    fun exitApp() {
        finish()
    }
}