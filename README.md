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
The sample data is in `mockapi_lines.json` and the setup steps are in `MOCKAPI_SETUP.md` (both in the folder above this project).
The API address is the `BASE_URL` constant in `app/src/main/java/com/example/beiruttransit/data/RetrofitClient.kt`.

## How to run

1. Open the `BeirutTransit` folder in Android Studio.
2. Set `BASE_URL` in `RetrofitClient.kt` to your MockAPI address (it must end with `/`).
3. Start an emulator and press Run.

Or from a terminal:

```
gradlew assembleDebug
```
