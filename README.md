# PT Set Tracker

A very small Android app for physical therapy exercises. It counts your reps and times each one. Nothing is saved.

- **Start rep** starts the timer. **Rep done** stops it and adds one rep. The time of that rep stays on screen.
- **−1 rep** undoes a mis-tap. **Clear** resets the count and the timer for the next exercise.
- The screen stays on while the app is open.

## Build and install

You need JDK 17+ and the Android SDK (`ANDROID_HOME` or `local.properties` with `sdk.dir=...`).

```sh
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```
