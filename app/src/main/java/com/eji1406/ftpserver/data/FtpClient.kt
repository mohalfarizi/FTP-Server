package com.eji1406.ftpserver.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.transformLatest

data class FtpTransfer(
    val type: FtpLogType,
    val fileName: String,
    val startedAt: Long = System.currentTimeMillis(),
    val endedAt: Long? = null,
) {
    val durationMs: Long? get() = endedAt?.let { it - startedAt }
}

class FtpClient(
    val id: Long,
    val address: String,
    firstConnectedAt: Long = System.currentTimeMillis(),
    connectedAt: Long = firstConnectedAt,
    lastSeenAt: Long = firstConnectedAt,
    authStatus: AuthStatus? = null,
    currentPath: String? = null,
    lastAction: FtpLogType? = null,
    lastActionFile: String? = null,
    activeTransfer: FtpTransfer? = null
) {
    var connectedAt by mutableLongStateOf(connectedAt)
    var lastSeenAt by mutableLongStateOf(lastSeenAt)
    var lastAuthStatus by mutableStateOf<AuthStatus?>(authStatus)
    var currentPath by mutableStateOf(currentPath)
    var lastAction by mutableStateOf(lastAction)
    var lastActionFile by mutableStateOf(lastActionFile)

    val transferSpeed = MutableStateFlow("—" to "—")

    private val _transfers = MutableStateFlow<FtpTransfer?>(null)
    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val activeTransfer: Flow<FtpTransfer?> = _transfers
        .transformLatest { transfer ->
            when {
                transfer != null && transfer.endedAt == null -> emit(transfer)
                else -> {
                    delay(1000)
                    emit(null)
                }
            }
        }

    init {
        if (activeTransfer != null) _transfers.tryEmit(activeTransfer)
    }

    enum class AuthStatus { SUCCESS, FAIL }

    fun notifyConnected() {
        connectedAt = System.currentTimeMillis()
        lastSeenAt = System.currentTimeMillis()
    }

    fun notifyDisconnected() {
        _transfers.tryEmit(null)
        lastSeenAt = System.currentTimeMillis()
    }

    fun notifyAuth(success: Boolean) {
        lastAuthStatus = if (success) AuthStatus.SUCCESS else AuthStatus.FAIL
        lastSeenAt = System.currentTimeMillis()
    }

    fun updateCurrentPath(path: String) {
        currentPath = path
        lastSeenAt = System.currentTimeMillis()
    }

    fun notifyActivity(action: FtpLogType, file: String? = null) {
        lastAction = action
        lastActionFile = file
        lastSeenAt = System.currentTimeMillis()
    }

    fun notifyTransferStart(type: FtpLogType, fileName: String) {
        _transfers.tryEmit(FtpTransfer(type, fileName))
        lastSeenAt = System.currentTimeMillis()
    }

    suspend fun notifyTransferEnd() {
        lastAction = _transfers.first()?.type
        lastActionFile = _transfers.first()?.fileName
        _transfers.tryEmit(_transfers.first()?.copy(endedAt = System.currentTimeMillis()))
        lastSeenAt = System.currentTimeMillis()
    }

    override fun equals(other: Any?): Boolean {
        return hashCode() == other?.hashCode()
    }

    override fun hashCode(): Int {
        return id.hashCode()
    }
}