package com.adijr.todolist.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.adijr.todolist.ui.dashboard.DashboardViewModel
import com.adijr.todolist.ui.navigation.Destination
import com.adijr.todolist.ui.navigation.TidyBottomBar
import com.adijr.todolist.ui.theme.TidyTheme
import org.koin.compose.viewmodel.koinViewModel

/**
 * Stateful entry point: wires [DashboardViewModel] to the stateless [MainScreenContent].
 */
@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    viewModel: DashboardViewModel = koinViewModel(),
) {
    val viewState by viewModel.viewStateFlow.collectAsStateWithLifecycle()
    MainScreenContent(
        selectedDestination = viewState.selectedDestination,
        onDestinationSelect = viewModel::onDestinationSelect,
        modifier = modifier,
    )
}

/**
 * Main screen skeleton: themed background + bottom navigation.
 * Tab content comes later.
 */
@Composable
fun MainScreenContent(
    selectedDestination: Destination,
    onDestinationSelect: (Destination) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = TidyTheme.colors

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = colors.background,
        bottomBar = {
            TidyBottomBar(
                selectedDestination = selectedDestination,
                onDestinationSelect = onDestinationSelect,
            )
        },
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            // Placeholder header so each tab is visibly distinct; replace with real screens.
            Text(
                text = selectedDestination.label,
                color = colors.ink,
                style = TidyTheme.typography.screenTitle,
                modifier = Modifier.padding(
                    start = 24.dp,
                    top = 24.dp,
                ),
            )
        }
    }
}

@Preview
@Composable
private fun MainScreenPreview() {
    TidyTheme(isDarkTheme = false) {
        MainScreenContent(
            selectedDestination = Destination.Today,
            onDestinationSelect = {},
        )
    }
}

@Preview
@Composable
private fun MainScreenDarkPreview() {
    TidyTheme(isDarkTheme = true) {
        MainScreenContent(
            selectedDestination = Destination.Today,
            onDestinationSelect = {},
        )
    }
}
