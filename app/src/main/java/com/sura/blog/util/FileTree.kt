package com.sura.blog.util

import android.util.Log
import timber.log.Timber
import java.io.File
import java.io.FileWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Custom Timber Tree that writes logs to a file.
 * Useful for debugging release builds or capturing logs for crash reports.
 */
class FileTree : Timber.Tree() {

    private val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US)

    override fun log(priority: Int, tag: String?, message: String, t: Throwable?) {
        try {
            val logFile = getLogFile()
            val timestamp = dateFormat.format(Date())
            val priorityChar = when (priority) {
                Log.VERBOSE -> "V"
                Log.DEBUG -> "D"
                Log.INFO -> "I"
                Log.WARN -> "W"
                Log.ERROR -> "E"
                else -> "?"
            }

            val logEntry = buildString {
                append("$timestamp $priorityChar/$tag: $message")
                if (t != null) {
                    append("\n")
                    append(Log.getStackTraceString(t))
                }
                append("\n")
            }

            FileWriter(logFile, true).use { writer ->
                writer.append(logEntry)
            }
        } catch (e: Exception) {
            // Silently fail - don't crash the app for logging
        }
    }

    private fun getLogFile(): File {
        val logDir = File("/data/data/com.sura.blog/files/logs")
        if (!logDir.exists()) {
            logDir.mkdirs()
        }
        return File(logDir, "app.log")
    }
}