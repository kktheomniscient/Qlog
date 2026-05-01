# Qlog

Qlog is a lightning-fast "Time and Money Tracker" Android app built for one-handed, immediate logging. It is launched by an Accessibility Service bound to a Essential Key button on Nothing Phones so you can log an entry and instantly return to whatever you were doing.

## Highlights

- Quick-input bottom-sheet style UI with Time/Money toggle
- Local persistence via Room
- Simple MVVM architecture with Flow for reactive history
- History view grouped by day with separate Money/Time sections
- Debug-signed release builds for personal distribution

## Tech Stack

- Kotlin + Jetpack Compose (Material 3)
- Room (SQLite)
- Hilt (DI)
- Compose Navigation
- Coroutines + Flow

## Project Structure

- app/src/main/java/.../ui/tracker: input + history screens
- app/src/main/java/.../data: Room entities/DAO/database + repository
- app/src/main/java/.../ui/tracker/TrackerViewModel: state + history grouping

## Build and Run

### Debug build

```
./deploy.ps1
```

### Release build (debug-signed)

This project signs release builds with the debug keystore for personal use.

```
./deploy_final.ps1
```

The release APK is installed with:

```
adb install -r app\build\outputs\apk\release\app-release.apk
```

## App Icon and Name

- App name: update `app_name` in app/src/main/res/values/strings.xml
- Icons: adaptive icon config is in app/src/main/res/mipmap-anydpi-v26/
- Density bitmaps are in app/src/main/res/mipmap-\*/

## Notes

- Works with the Essential Key on Nothing phones.
- Release builds are debug-signed for local distribution only. For Play Store or public sharing, use a proper release keystore.
- If the device already has a build signed with a different key, uninstall before installing a new APK.

## License

MIT - see LICENSE
