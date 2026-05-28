package com.eji1406.ftpserver.data

class SpeedTracker {
    private val lock = Any()
    private val windowMs = 2000L // wider window = smoother reading
    private val window = ArrayDeque<Pair<Long, Long>>()

    fun record(bytes: Long) {
        val now = System.currentTimeMillis()
        synchronized(lock) {
            window.addLast(now to bytes)
            pruneOld(now)
        }
    }
    private fun pruneOld(now: Long) {
        while (window.isNotEmpty() && window.first().first < now - windowMs) {
            window.removeFirst()
        }
    }
}