package com.eji1406.ftpserver.data.utils

import android.net.Uri
import android.os.Environment
import android.provider.DocumentsContract

fun Uri.toRealPath(): String? {
    val docId = DocumentsContract.getTreeDocumentId(this)
    val split = docId.split(":")
    val type = split[0]
    val relativePath = split.getOrNull(1) ?: ""

    return when {
        type.equals("primary", ignoreCase = true) ->
            "${Environment.getExternalStorageDirectory()}/$relativePath"
        type.equals("home", ignoreCase = true) ->
            "${Environment.getExternalStorageDirectory()}/Documents/$relativePath"
        else ->
            "/storage/$type/$relativePath" // SD card
    }
}