package com.sura.blog.util

import timber.log.Timber

/**
 * Tagged logging utilities for organized log output.
 * Use these instead of Timber.tag() for consistent tagging.
 */
object Log {

    // Tag constants
    const val TAG_NETWORK = "Network"
    const val TAG_DATABASE = "Database"
    const val TAG_UI = "UI"
    const val TAG_VIEWMODEL = "ViewModel"
    const val TAG_REPOSITORY = "Repository"
    const val TAG_USE_CASE = "UseCase"

    // Network logs
    fun network(message: String) = Timber.tag(TAG_NETWORK).d(message)
    fun network(message: () -> String) = Timber.tag(TAG_NETWORK).d(message())
    fun networkError(message: String, throwable: Throwable) = Timber.tag(TAG_NETWORK).e(throwable, message)
    fun networkError(message: () -> String, throwable: Throwable) = Timber.tag(TAG_NETWORK).e(throwable, message())

    // Database logs
    fun database(message: String) = Timber.tag(TAG_DATABASE).d(message)
    fun database(message: () -> String) = Timber.tag(TAG_DATABASE).d(message())
    fun databaseError(message: String, throwable: Throwable) = Timber.tag(TAG_DATABASE).e(throwable, message)
    fun databaseError(message: () -> String, throwable: Throwable) = Timber.tag(TAG_DATABASE).e(throwable, message())

    // UI logs
    fun ui(message: String) = Timber.tag(TAG_UI).d(message)
    fun ui(message: () -> String) = Timber.tag(TAG_UI).d(message())

    // ViewModel logs
    fun viewModel(message: String) = Timber.tag(TAG_VIEWMODEL).d(message)
    fun viewModel(message: () -> String) = Timber.tag(TAG_VIEWMODEL).d(message())

    // Repository logs
    fun repository(message: String) = Timber.tag(TAG_REPOSITORY).d(message)
    fun repository(message: () -> String) = Timber.tag(TAG_REPOSITORY).d(message())

    // UseCase logs
    fun useCase(message: String) = Timber.tag(TAG_USE_CASE).d(message)
    fun useCase(message: () -> String) = Timber.tag(TAG_USE_CASE).d(message())

    // Verbose logs
    fun v(message: String) = Timber.v(message)
    fun v(message: () -> String) = Timber.v(message())

    // Debug logs
    fun d(message: String) = Timber.d(message)
    fun d(message: () -> String) = Timber.d(message())

    // Info logs
    fun i(message: String) = Timber.i(message)
    fun i(message: () -> String) = Timber.i(message())

    // Warning logs
    fun w(message: String) = Timber.w(message)
    fun w(message: () -> String) = Timber.w(message())

    // Error logs
    fun e(message: String) = Timber.e(message)
    fun e(message: () -> String) = Timber.e(message())
    fun e(throwable: Throwable, message: String) = Timber.e(throwable, message)
    fun e(throwable: Throwable, message: () -> String) = Timber.e(throwable, message())

    // Assert logs
    fun wtf(message: String) = Timber.wtf(message)
    fun wtf(message: () -> String) = Timber.wtf(message())
    fun wtf(throwable: Throwable, message: String) = Timber.wtf(throwable, message)
}