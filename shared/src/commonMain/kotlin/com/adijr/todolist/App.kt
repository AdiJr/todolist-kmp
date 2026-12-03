package com.adijr.todolist

import androidx.compose.runtime.Composable
import com.adijr.todolist.ui.screens.MainScreen
import com.adijr.todolist.ui.theme.TidyTheme

@Composable
fun App() {
    TidyTheme {
        MainScreen()
    }
}
