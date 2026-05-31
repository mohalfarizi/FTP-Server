package com.eji1406.ftpserver.ui.screen.logs

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.eji14.cattycat.navigation.PageNavigation
import com.eji14.cattycat.ui.screen.ScreenHolder
import com.eji1406.ftpserver.data.repository.FtpLogRepository

class LogsHolder(page: LogPages = LogPages.Clients, repository: FtpLogRepository) : ScreenHolder() {
    val nav = PageNavigation(page)
    var tabAtClient by mutableStateOf(true)

    var clients = repository.clients
}