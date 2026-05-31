package com.eji1406.ftpserver.ui.screen.logs

import com.eji14.cattycat.navigation.PageNavigation
import com.eji14.cattycat.navigation.PageNavigation.Holder

sealed class LogPages(
    identifier: String,
    routeKey: String = identifier,
    holder: Holder = Holder.DEFAULT
) : PageNavigation.Page(identifier, routeKey, holder) {
    object Clients : LogPages("Clients")
    object Logs : LogPages("Logs")
}