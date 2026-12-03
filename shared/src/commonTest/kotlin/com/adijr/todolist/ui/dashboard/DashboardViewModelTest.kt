package com.adijr.todolist.ui.dashboard

import com.adijr.todolist.ui.navigation.Destination
import kotlin.test.Test
import kotlin.test.assertEquals

class DashboardViewModelTest {

    private val viewModel = DashboardViewModel()

    @Test
    fun initialViewState_selectsInbox() {
        assertEquals(
            Destination.Inbox,
            viewModel.viewStateFlow.value.selectedDestination,
        )
    }

    @Test
    fun onDestinationSelect_updatesSelectedDestination() {
        Destination.entries.forEach { destination ->
            viewModel.onDestinationSelect(destination)

            assertEquals(
                destination,
                viewModel.viewStateFlow.value.selectedDestination,
            )
        }
    }

    @Test
    fun onDestinationSelect_sameDestinationTwice_keepsViewStateUnchanged() {
        viewModel.onDestinationSelect(Destination.Tags)
        val firstViewState = viewModel.viewStateFlow.value

        viewModel.onDestinationSelect(Destination.Tags)

        assertEquals(
            firstViewState,
            viewModel.viewStateFlow.value,
        )
    }
}
