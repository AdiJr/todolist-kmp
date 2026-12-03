package com.adijr.todolist

import androidx.compose.runtime.Composable
import com.adijr.todolist.di.appModule
import com.adijr.todolist.ui.screens.MainScreen
import com.adijr.todolist.ui.theme.TidyTheme
import org.koin.compose.KoinApplication
import org.koin.dsl.koinConfiguration

@Composable
fun App() {
    // Starting Koin from Compose keeps DI setup in common code: no Application class or iOS glue needed.
    KoinApplication(
        configuration = koinConfiguration(declaration = { modules(appModule) }),
        content = {
            TidyTheme {
                MainScreen()
            }
        },
    )
}
