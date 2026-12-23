# Contributing

- `Manifest.kt` reads a manifest, `Report.kt` finds out who asked and writes the text. Neither knows Gradle, so they are easy to test.
- `PermblamePlugin.kt` connects both to the Android build.

```
./gradlew test
bash sample/test.sh ../gradlew
```

The second line uses the plugin in the app in `sample`. It needs the Android SDK.

The plugin only uses the public interface of the Android Gradle Plugin (`com.android.build.api`). Please keep it that way, so that new versions don't break it.
