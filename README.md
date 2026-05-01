# MyWishListAppWithBoxDatabase

MyWishListAppWithBoxDatabase is a Kotlin Android wish list app using Jetpack Compose and Room. It supports creating, reading, updating, and deleting wish items in a local database.

## Features

- Wish list home screen
- Add wish screen
- Edit wish screen
- Delete wish items
- Local Room database
- DAO, repository, and ViewModel layers
- Flow-based database observation
- Compose Navigation

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- Compose Navigation
- Room
- ViewModel
- Kotlin Flow
- Android Gradle Plugin 8.6.1
- Compile SDK 35
- Minimum SDK 24

## Project Structure

```text
app/src/main/java/com/example/mywishlistappwithboxdatabase/
├── AddEditDetailView.kt
├── Graph.kt
├── HomeView.kt
├── MainActivity.kt
├── Navigation.kt
├── Screen.kt
├── TopAppBar.kt
├── Wish.kt
├── WishDOA.kt
├── WishDatabase.kt
├── WishListApp.kt
├── WishRepository.kt
└── WishViewModel.kt
```

## Setup

1. Open this folder in Android Studio.
2. Sync Gradle.
3. Run the `app` configuration.

## Build

```bash
./gradlew assembleDebug
```

## Run Tests

```bash
./gradlew test
```

## Notes

- The app ID is `com.example.mywishlistappwithboxdatabase`.
- The Android application class is `WishListApp`.
- The local database stores `Wish` records in `wish_table`.
