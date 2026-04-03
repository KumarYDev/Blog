package com.sura.blog

import android.app.Application
import com.sura.blog.util.FileTree
import com.sura.blog.util.Log
import timber.log.Timber

class BlogApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        setupTimber()
        logStartup()
    }

    private fun setupTimber() {
        if (!BuildConfig.TIMBER_LOG_ENABLED) {
            return
        }

        // Always plant DebugTree for debug builds (shows in logcat)
        Timber.plant(Timber.DebugTree())

        // Plant FileTree for additional file logging
        // In production, you might use Firebase Crashlytics tree here
        Timber.plant(FileTree())
    }

    private fun logStartup() {
        // Using tagged logging
        Log.d { "BlogApplication: Application started" }

        // Using lazy evaluation (only evaluates if logging enabled)
        Log.d { "Build type: ${BuildConfig.BUILD_TYPE}" }
        Log.d { "Timber enabled: ${BuildConfig.TIMBER_LOG_ENABLED}" }

        // Example of tagged logging
        Log.network("Network module initialized")
        Log.database("Database module initialized")
    }
}