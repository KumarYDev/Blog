# Android Development Learning Repository

Welcome to my Android development learning journey! This repository is designed as a practical, hands-on resource where each branch teaches a specific concept, library, or pattern in Android development.

---

## The Concept

### Why Branch-Based Learning?

Traditional tutorials often present information in isolation - you learn one thing but don't see how it connects to real app development. This repository takes a different approach:

| Traditional Learning | This Repository |
|---------------------|-----------------|
| Concepts taught in isolation | Each branch is a working Android app |
| Theory without practice | Practical implementation in real code |
| Hard to remember | Each branch has detailed documentation |
| No context | See how concepts integrate into a complete project |

### How It Works

1. **Each branch = One learning topic** - When you switch to a branch, you're looking at a complete, working feature
2. **Self-contained documentation** - Every branch has its own README explaining the what, why, and how
3. **Progressive complexity** - Start from basics, build up to advanced patterns
4. **Real-world context** - All features work within the same app, not isolated examples

---

## Available Branches

Click on any branch name to view its detailed documentation:

### 1. [main](https://github.com/hassainkumar/blog/tree/main) - Base Project
> **What's here:** A simple Android Compose app - the starting point
>
> **What you'll learn:**
> - Basic Android project structure
> - Jetpack Compose setup
> - How Android apps are organized
>
> [View Branch](https://github.com/hassainkumar/blog/tree/main)

---

### 2. [feature/timber-logging](https://github.com/hassainkumar/blog/tree/feature/timber-logging) - Timber Logging Setup
> **What's here:** Complete logging system using Timber library
>
> **What you'll learn:**
> - What is logging and why it matters
> - How to integrate third-party libraries
> - Application class initialization
> - Build configuration for feature toggles
> - Custom logging trees (file logging, tagged logging)
> - Lazy evaluation for performance
>
> [View Branch](https://github.com/hassainkumar/blog/tree/feature/timber-logging)

---

### Future Branches (Coming Soon)

| Branch | Topic | What You'll Learn |
|--------|-------|-------------------|
| `feature/retrofit` | Networking | Retrofit + OkHttp + JSON parsing |
| `feature/room` | Database | Room database with DAOs |
| `feature/hilt` | Dependency Injection | Hilt/Dagger setup |
| `feature/coroutines` | Async Operations | Kotlin Coroutines + Flow |
| `feature/mvvm` | Architecture | MVVM pattern with ViewModel |
| `feature/clean-architecture` | Clean Architecture | Repository pattern + UseCases |
| `feature/navigation` | Navigation | Jetpack Navigation Compose |
| `feature/testing` | Unit Testing | JUnit + MockK setup |

---

## How to Use This Repository

### Option 1: Browse Online

Simply click the branch links above to explore each feature directly on GitHub.

### Option 2: Clone and Explore Locally

```bash
# Clone the repository
git clone https://github.com/hassainkumar/blog.git

# Navigate to the project
cd blog

# List all branches
git branch -a

# Switch to a specific branch
git checkout feature/timber-logging

# Read the branch-specific README
cat README.md
```

### Option 3: Build and Run

Each branch contains a complete, working Android app:

```bash
# Build the debug APK
./gradlew assembleDebug

# Run on connected device/emulator
./gradlew installDebug
```

---

## Repository Structure

```
blog/
├── app/
│   ├── src/main/
│   │   ├── java/com/sura/blog/
│   │   │   ├── MainActivity.kt       # Main entry point
│   │   │   ├── BlogApplication.kt    # App initialization
│   │   │   └── util/                 # Utility classes
│   │   ├── res/                      # Resources (layouts, strings, etc.)
│   │   └── AndroidManifest.xml       # App manifest
│   └── build.gradle.kts               # App build config
├── gradle/
│   └── libs.versions.toml             # Version catalog
├── build.gradle.kts                   # Root build config
└── settings.gradle.kts                # Project settings
```

---

## Contributing

This repository is primarily for personal learning, but if you spot any issues or have suggestions:

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

---

## Author

**Hassain Kumar**

- GitHub: [hassainkumar](https://github.com/hassainkumar)
- Feel free to reach out for questions or collaboration!

---

## License

This project is for educational purposes. Feel free to learn from it and use the code in your own projects.

---

*Last updated: April 2026*