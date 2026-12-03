package com.adijr.todolist.ui.navigation

import org.jetbrains.compose.resources.DrawableResource
import todolistkmp.shared.generated.resources.Res
import todolistkmp.shared.generated.resources.ic_inbox
import todolistkmp.shared.generated.resources.ic_tags
import todolistkmp.shared.generated.resources.ic_today
import todolistkmp.shared.generated.resources.ic_upcoming

/**
 * Top-level destinations shown in the bottom navigation bar.
 */
enum class Destination(val label: String, val icon: DrawableResource) {

    Inbox("Inbox", Res.drawable.ic_inbox),
    Today("Today", Res.drawable.ic_today),
    Upcoming("Upcoming", Res.drawable.ic_upcoming),
    Tags("Tags", Res.drawable.ic_tags),
}
