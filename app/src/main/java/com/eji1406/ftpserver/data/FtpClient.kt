package com.eji1406.ftpserver.data

data class FtpTransfer(
    val type: FtpLogType,       // UPLOAD or DOWNLOAD
    val fileName: String,
    val startedAt: Long = System.currentTimeMillis(),
)

data class FtpClient(
    val ip: String,
    val connectedAt: Long = System.currentTimeMillis(),
    val lastSeenAt: Long = System.currentTimeMillis(),
    val lastAuthStatus: AuthStatus? = null,
    val currentPath: String? = null,
    val lastAction: FtpLogType? = null,
    val lastActionFile: String? = null,
    val activeTransfer: FtpTransfer? = null,   // null = idle
) {
    enum class AuthStatus { SUCCESS, FAIL }

    fun notifyConnected() = copy(lastSeenAt = System.currentTimeMillis())

    fun notifyDisconnected() = copy(
        lastSeenAt = System.currentTimeMillis(),
        activeTransfer = null,
    )

    fun notifyAuth(success: Boolean) = copy(
        lastAuthStatus = if (success) AuthStatus.SUCCESS else AuthStatus.FAIL,
        lastSeenAt = System.currentTimeMillis(),
    )

    fun updateCurrentPath(path: String) = copy(
        currentPath = path,
        lastSeenAt = System.currentTimeMillis(),
    )

    fun notifyActivity(action: FtpLogType, file: String? = null) = copy(
        lastAction = action,
        lastActionFile = file,
        lastSeenAt = System.currentTimeMillis(),
    )

    fun notifyTransferStart(type: FtpLogType, fileName: String) = copy(
        activeTransfer = FtpTransfer(type, fileName),
        lastSeenAt = System.currentTimeMillis(),
    )

    fun notifyTransferEnd() = copy(
        activeTransfer = null,
        lastAction = activeTransfer?.type,
        lastActionFile = activeTransfer?.fileName,
        lastSeenAt = System.currentTimeMillis(),
    )

    val isTransferring get() = activeTransfer != null
}