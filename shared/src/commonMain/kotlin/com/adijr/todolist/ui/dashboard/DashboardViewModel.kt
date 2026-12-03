package com.adijr.todolist.ui.dashboard

import androidx.lifecycle.ViewModel
import com.adijr.todolist.ui.navigation.Destination
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

/**
 * Holds the dashboard's [DashboardViewState] and handles its user actions.
 */
class DashboardViewModel : ViewModel() {

    val viewStateFlow: StateFlow<DashboardViewState>
        field = MutableStateFlow(DashboardViewState())

    /**
     * Switches the dashboard to the tab for [destination].
     */
    fun onDestinationSelect(destination: Destination) {
        viewStateFlow.update { it.copy(selectedDestination = destination) }
    }
}

/**
 * State of the main dashboard screen.
 * Task and tag data will be added here later.
 */
data class DashboardViewState(val selectedDestination: Destination = Destination.Inbox)
