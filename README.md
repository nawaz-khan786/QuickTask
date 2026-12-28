# QuickTask – Daily Task Manager

## Project Description

QuickTask is a simple and modern single-screen Android application built using Kotlin and Jetpack Compose. It helps users organize and manage their daily tasks through an easy-to-use interface.

## Features

- Add new tasks.
- Prevent empty task submissions.
- Mark tasks as completed or incomplete.
- Delete tasks instantly.
- Display total task count.
- Display completed task count.
- Automatically update task statistics.
- Show an empty-state message when no tasks exist.
- Clean and responsive Material 3 UI.

## Technology Stack

- Kotlin
- Jetpack Compose
- Material 3
- Android Studio
- Compose State Management (`remember`, `mutableStateOf`)

## Project Structure

- `MainActivity.kt` – Application entry point.
- `QuickTaskScreen.kt` – Main UI and task management functionality.
- `ui/theme/` – Application theme and styling.

## Setup Instructions

1. Clone the repository:

   ```bash
   git clone https://github.com/nawaz-khan786/QuickTask.git
   ```

2. Open the project in Android Studio.
3. Wait for Gradle Sync to complete.
4. Run the application on an Android emulator or connected Android device.

## How It Works

1. Enter a task in the text field.
2. Press the Add Task button.
3. Use the checkbox to complete or undo a task.
4. Press the delete icon to remove a task.
5. View updated task statistics automatically.

## State Management

The application uses Jetpack Compose state management with `remember` and `mutableStateOf`. Tasks are stored in memory and are not permanently saved.

## Testing

The application was run on an Android emulator.

Tested functionality:

- Application launch.
- Adding tasks.
- Empty task validation.
- Completing and uncompleting tasks.
- Automatic task count updates.
- Deleting tasks.
- Empty-state display.

## Application Architecture

- Single Activity.
- Single Screen.
- No navigation.
- No database.
- No Firebase.
- No external API.

## License

This project is intended for educational and learning purposes.