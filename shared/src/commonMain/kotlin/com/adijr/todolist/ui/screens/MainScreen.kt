package com.adijr.todolist.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.adijr.todolist.ui.navigation.Destination
import com.adijr.todolist.ui.navigation.TidyBottomBar
import com.adijr.todolist.ui.theme.TidyTheme

/** Main screen skeleton: themed background + bottom navigation. Tab content comes later. */
@Composable
fun MainScreen() {
    val colors = TidyTheme.colors
    var selected by remember { mutableStateOf(Destination.Inbox) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = colors.background,
        bottomBar = { TidyBottomBar(selected = selected, onSelect = { selected = it }) },
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            // Placeholder header so each tab is visibly distinct; replace with real screens.
            Text(
                text = selected.label,
                color = colors.ink,
                style = TidyTheme.typography.screenTitle,
                modifier = Modifier.padding(start = 24.dp, top = 24.dp),
            )
        }
    }
}
