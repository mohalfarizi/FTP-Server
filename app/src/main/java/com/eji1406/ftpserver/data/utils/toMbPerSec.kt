package com.eji1406.ftpserver.data.utils

fun Long.toMbPerSec(): String {
    val mb = this / 1_048_576.0
    return "%.1f".format(mb)
}