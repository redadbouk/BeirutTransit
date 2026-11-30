# Beirut Transit

A public transportation commute planner for Beirut. Kotlin, Jetpack Compose, Material 3.

## Features

| Feature | Owner | Files |
|---|---|---|
| Route planner: pick From and To stops, search the lines, save a trip | Reda Dbouk | `PlannerScreen.kt` |
| Saved trips: list of saved trips kept in SharedPreferences, with Delete | Ali Yatim | `SavedScreen.kt`, `TripStorage.kt`, `SavedTrip.kt` |
| Lines: list of all lines, tap one to see its stops and departure times | Ali Kassem | `LinesScreen.kt`, `LineDetailScreen.kt` |

Shared files: `TransitViewModel.kt` (data and state), `AppNav.kt` (bottom bar and navigation), `RetrofitClient.kt` (API).

## Data

The lines come from a MockAPI resource called `lines` using Retrofit.
The sample data is in [mockapi_lines.json](mockapi_lines.json).
The app is already connected to our MockAPI project, so there is nothing to set up.
To use your own, follow [MOCKAPI_SETUP.md](MOCKAPI_SETUP.md).

## How to run

You need Android Studio and an internet connection.

1. Clone this repository.
2. Open the project folder in Android Studio and wait for the Gradle sync to finish.
3. Start an emulator (or plug in a phone with USB debugging) and press Run.

Or from a terminal, with the Android SDK set up:

```
gradlew assembleDebug
```
