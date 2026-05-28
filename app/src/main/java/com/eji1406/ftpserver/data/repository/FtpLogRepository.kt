package com.eji1406.ftpserver.data.repository

import com.eji1406.ftpserver.data.FtpDatabase
import com.eji1406.ftpserver.data.FtpLogEvent

class FtpLogRepository(val database: FtpDatabase) {

    suspend fun insertLog(event: FtpLogEvent) {
        database.logDao().insert(event)
    }

    suspend fun deleteAllLogs() {
        database.logDao().deleteBefore(System.currentTimeMillis())
    }
}