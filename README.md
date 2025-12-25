# SmartToDo

SmartToDo is a modern Android application built with **Kotlin** and **Jetpack Compose**. It provides a clean and efficient way to manage daily tasks, featuring a robust local database and a polished user interface following **Material 3** design guidelines.

## 📱 Features

*   **Task Management**: Create, read, update, and delete to-dos effortlessly.
*   **Onboarding Flow**: A welcoming onboarding experience for first-time users.
*   **Local Persistence**: All data is stored locally using **Room Database**, ensuring offline availability.
*   **User Preferences**: App settings and state are managed using **Proto DataStore**.
*   **Modern UI**: Fully declarative UI built with Jetpack Compose and Material 3 components.
*   **Navigation**: Seamless transitions between screens using Navigation Compose.

## 🛠 Tech Stack

*   **Language**: [Kotlin](https://kotlinlang.org/)
*   **UI Framework**: [Jetpack Compose](https://developer.android.com/jetbrains/compose)
*   **Design System**: [Material 3](https://m3.material.io/)
*   **Architecture**: MVVM (Model-View-ViewModel) + Clean Architecture principles
*   **Data Persistence**:
    *   [Room](https://developer.android.com/training/data-storage/room) (SQLite object mapping)
    *   [DataStore](https://developer.android.com/topic/libraries/architecture/datastore) (Preferences)
*   **Dependency Injection**: Manual / Hilt (if applicable, checked dependencies: standard Android ones found)
*   **Asynchronous Processing**: [Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) & [Flow](https://kotlinlang.org/docs/flow.html)

## 📂 Project Structure

This project follows a clean feature-based structure for better scalability and maintainability.

```text
app/src/main/java/com/example/smarttodo
├── data                 # Data layer (Repository Impl, Data Sources)
│   ├── local            # Room database, DAOs
│   ├── preference       # DataStore preference management
│   └── repository       # Repository implementations
├── domain               # Domain layer (Business Logic)
│   ├── model            # Domain Entities (Task)
│   ├── repository       # Repository Interfaces
│   └── usecase          # Use Cases containing business rules
├── ui                   # Presentation layer (MVVM)
│   ├── navigation       # Navigation graph and destination definitions
│   ├── onboarding       # Onboarding screens and logic
│   ├── task             # Task management screens (List, Add, Edit)
│   └── theme            # Material 3 theme, shapes, and typography configuration
├── MainActivity.kt      # Application entry point
└── SmartToDoApplication.kt # Application class / Dependency Injection container
```

## 🚀 Setup & Installation

1.  **Clone the repository**:
    ```bash
    git clone https://github.com/your-username/smart-todo.git
    ```
2.  **Open in Android Studio**:
    *   Launch Android Studio.
    *   Select **Open** and navigate to the cloned project folder.
3.  **Sync Gradle**:
    *   Allow Gradle to sync and download all dependencies.
4.  **Run the App**:
    *   Connect a physical device or start an emulator.
    *   Click the **Run** button (green play icon).

## 🤝 Contribution

Contributions are welcome! If you find any issues or have suggestions for improvements, please open an issue or submit a pull request.

## 📄 License

This project is licensed under the [MIT License](LICENSE).
