# Timber Logging Setup in Blog App

This document explains how logging works in the Blog Android app. Logging is like a digital notebook that records what's happening inside the app - helpful for finding problems and understanding how the app runs.

---

## Table of Contents

1. [What is Logging?](#what-is-logging)
2. [Why Timber?](#why-timber)
3. [How Logging is Set Up](#how-logging-is-set-up)
4. [Controlling Logs with a Switch](#controlling-logs-with-a-switch)
5. [Advanced Features](#advanced-features)
6. [How to Use Logging in Code](#how-to-use-logging-in-code)

---

## What is Logging?

Imagine a security camera in a store. When something goes wrong, you can look at the recording to see what happened. Logging is similar - it's a record of what the app does, stored in text format.

When the app runs, it can write messages like:
- "App started successfully"
- "User clicked the login button"
- "Something went wrong: couldn't connect to internet"

These messages help developers:
- Find bugs (problems in the app)
- Understand how users use the app
- Fix issues that happen on phones we can't physically check

---

## Why Timber?

In Android, there are multiple ways to write logs. Timber is a special library that makes logging easier and safer:

| Without Timber | With Timber |
|----------------|--------------|
| You must add a "tag" to every log | Tags can be added automatically |
| Logs might still run in released apps (slows down app) | Easy to turn off completely |
| No lazy evaluation | Can skip expensive calculations when logging is off |
| Basic logging only | Supports multiple "destinations" (logcat, files, crash reporting) |

**Think of Timber as a smart recorder:**
- It can automatically organize logs by category
- It can turn itself off when you don't need it
- It can send logs to different places

---

## How Logging is Set Up

### 1. Adding Timber to the Project

First, we added Timber as a dependency. Think of this as installing the recording app on your phone.

**File: `gradle/libs.versions.toml`** (version catalog)
```
timber = "5.0.1"
```

**File: `app/build.gradle.kts`** (build configuration)
```kotlin
implementation(libs.timber)
```
This line tells the build system to include Timber in the app.

### 2. The Application Class

When you open an Android app, a special "Application" class runs first - before any screen appears. This is the perfect place to set up logging because:

1. It runs before anything else
2. It only runs once
3. It stays active the entire time the app is open

**File: `BlogApplication.kt`**

```kotlin
class BlogApplication : Application() {

    override fun onCreate() {
        super.onCreate()  // Always call this first!

        setupTimber()    // Set up the logging system
        logStartup()    // Write some initial messages
    }
}
```

This class extends `Application`, which is Android's way of saying "this is the starting point for my app."

### 3. Setting Up the Logging Trees

Timber uses the idea of "Trees" - each Tree is a different destination for logs:

| Tree Type | Where Logs Go | When to Use |
|-----------|---------------|--------------|
| DebugTree | Logcat (Android Studio) | During development |
| FileTree | A file on the device | Debugging release builds |
| CrashlyticsTree | Firebase (if added) | Production apps |

**Code in BlogApplication:**
```kotlin
private fun setupTimber() {
    if (!BuildConfig.TIMBER_LOG_ENABLED) {
        return  // Turn off if switch is off
    }

    Timber.plant(Timber.DebugTree())  // Plant the logcat tree
    Timber.plant(FileTree())          // Also plant the file tree
}
```

**Why "plant"?**
Just like planting seeds grows into trees, "planting" a Timber tree starts the logging destination. You can plant multiple trees to send logs to multiple places at once!

---

## Controlling Logs with a Switch

We added a special "switch" (called a buildConfigField) that can turn logging on or off without changing code.

**Location: `app/build.gradle.kts`**
```kotlin
buildConfigField("boolean", "TIMBER_LOG_ENABLED", "true")
```

This creates a boolean (true/false) value called `TIMBER_LOG_ENABLED` in the app.

- `true` = Logging is ON
- `false` = Logging is OFF

**Why is this useful?**

1. **Testing in production**: You can send a version to testers with logging on
2. **Release builds**: You can turn off logging in the final released app for better performance
3. **Debugging specific issues**: Turn on logs just when you need to find a problem

To change this value, edit the `"true"` part to `"false"` in the build.gradle.kts file, then rebuild the app.

---

## Advanced Features

### 1. Tagged Logging

Instead of writing generic messages, we can "tag" logs to organize them. This is like adding labels to your security camera footage.

**Categories available:**
- `Log.network()` - For internet/API related messages
- `Log.database()` - For database operations
- `Log.ui()` - For user interface events
- `Log.viewModel()` - For business logic events
- `Log.repository()` - For data access
- `Log.useCase()` - For specific app actions

**Example usage:**
```kotlin
Log.network("Fetching user profile from server")
Log.database("Saved new post to local database")
Log.ui("User clicked the submit button")
```

**Benefits:**
- Easy to filter logs in Android Studio (search for "Network" tag)
- Clear organization of what part of the app is doing what

### 2. Lazy Evaluation

Sometimes creating a log message can be slow (like calculating something complex). Lazy evaluation means "only calculate this message if logging is actually turned on."

**Two ways to write logs:**

```kotlin
// WAY 1: Always calculates (even if logging is off - wasteful!)
Log.d("User data: " + fetchAllUserData())

// WAY 2: Only calculates if logging is on (efficient!)
Log.d { "User data: ${fetchAllUserData()}" }
```

The second way uses `{}` instead of `()` - this tells Timber "only run this code if someone is actually listening to the logs."

### 3. FileTree - Logs to File

We created a custom `FileTree` that writes logs to a file on the device. This is helpful when:
- You can't connect to Android Studio
- You're testing on a friend's phone
- You want to keep a record of what happened before an app crash

**Where the file goes:**
```
/data/data/com.sura.blog/files/logs/app.log
```

**Note:** On modern Android versions, this location is private and only accessible with special permissions or on a rooted device.

### 4. Error Logging with Stack Traces

When something goes wrong, we can log the error AND the "stack trace" - which is like a breadcrumb trail showing exactly where in the code the problem occurred.

```kotlin
try {
    // Some code that might fail
    riskyOperation()
} catch (e: Exception) {
    Log.e(e, "The operation failed!")  // Logs the error with details
}
```

---

## How to Use Logging in Code

### Starting to Log in Any Class

Simply import the Log utility:

```kotlin
import com.sura.blog.util.Log
```

### Basic Logging Examples

```kotlin
// Debug message - for tracking what's happening
Log.d("User opened the app")

// Info message - for important events
Log.i("User successfully logged in")

// Warning message - for potential problems
Log.w("Network is slow")

// Error message - for actual problems
Log.e("Failed to save data")

// Error with exception
try {
    // something that might fail
} catch (e: Exception) {
    Log.e(e, "Login failed")
}
```

### Tagged Logging Examples

```kotlin
// When making network requests
Log.network("Sending login request")
Log.network { "Response received: $responseData" }

// When working with databases
Log.database("Inserting new post")
Log.databaseError("Failed to delete: ${e.message}")

// For UI events
Log.ui("Main screen opened")
Log.ui("User tapped delete button")
```

### Using with ViewModels (Business Logic)

```kotlin
class MyViewModel : ViewModel() {

    fun loadData() {
        Log.viewModel("Loading user data...")

        try {
            val data = repository.getUser()
            Log.viewModel("Data loaded: ${data.size} items")
        } catch (e: Exception) {
            Log.viewModel("Error loading data: ${e.message}")
        }
    }
}
```

---

## Summary

| Component | Purpose |
|-----------|---------|
| **Timber Library** | The core logging system |
| **BlogApplication** | Initializes logging when app starts |
| **TIMBER_LOG_ENABLED** | Master switch to turn logging on/off |
| **Log object** | Easy-to-use logging functions with tags |
| **FileTree** | Writes logs to a file (for advanced debugging) |

### Why This Setup is Good

1. **Organized**: Tags make it easy to find relevant logs
2. **Efficient**: Lazy evaluation prevents slowdowns
3. **Flexible**: Multiple trees can send logs to different places
4. **Controllable**: Easy to enable/disable logging with one switch
5. **Production-ready**: Can add crash reporting for released apps

---

## Quick Reference

### Log Levels (Priority from lowest to highest)
1. `Log.v()` - Verbose (most detailed, usually not used)
2. `Log.d()` - Debug (development use)
3. `Log.i()` - Info (general information)
4. `Log.w()` - Warning (potential issue)
5. `Log.e()` - Error (something went wrong)
6. `Log.wtf()` - What a Terrible Failure (critical error)

### Log Tags Available
- `Log.network()` - Internet/API calls
- `Log.database()` - Database operations
- `Log.ui()` - User interface
- `Log.viewModel()` - Business logic
- `Log.repository()` - Data layer
- `Log.useCase()` - App actions

---

*This document was created to help anyone understand the Timber logging implementation in the Blog app. For more technical details, refer to the source code comments.*