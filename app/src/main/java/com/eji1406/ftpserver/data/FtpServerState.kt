package com.eji1406.ftpserver.data

/**
 * Represents the current state of the FTP server.
 */
sealed class FtpServerState {

    /** Server is idle and not running. */
    data object Stopped : FtpServerState()

    /** Server is in the process of starting up. */
    data object Starting : FtpServerState()

    data class Running(
        val ip: String, // e.g 192.168.0.8
        val port: Int // e.g 2121
    ) : FtpServerState() {
        /** Full FTP address shown to the user, e.g. "ftp://192.168.1.5:2121". */
        val address: String get() = "ftp://$ip:$port"
    }

    data class Error(
        val reason: String,
        val type: ErrorType,
    ) : FtpServerState() {
        enum class ErrorType {
            PORT_IN_USE,
            INVALID_PORT,
            WIFI_UNAVAILABLE,
            PERMISSION_DENIED,
            UNKNOWN,
        }
    }
}