package com.eji1406.ftpserver.data

import androidx.compose.runtime.Stable

@Stable
data class ClientTransferSpeed(
    val clientIp: String,
    val uploadBytesPerSec: Long,
    val downloadBytesPerSec: Long,
)

@Stable
data class TransferSpeed(
    val uploadBytesPerSec: Long,
    val downloadBytesPerSec: Long,
    val perClient: List<ClientTransferSpeed> = emptyList(),
)