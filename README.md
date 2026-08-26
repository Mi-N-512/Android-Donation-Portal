# Android Donation Portal

An Android/Kotlin prototype for a donation portal with Firebase email/password registration and login.

## What it does

- Presents a landing screen with Register and Login choices.
- Creates accounts with Firebase Authentication.
- Signs existing users in and opens a dashboard after successful authentication.
- Provides dashboard placeholders for donations, a calculator, history, and logout.

The dashboard buttons are visual placeholders; donation processing, calculations, history storage, and logout behavior are not implemented.

## Technology

- Kotlin and Android Views
- Firebase Authentication
- AndroidX Credentials dependencies
- Android Gradle Plugin 8.8.2
- Minimum Android SDK 28; compile/target SDK 35

## Firebase setup

The original Firebase configuration was intentionally excluded because it contained a project API key. Create or select a Firebase Android app with package name `com.world.donations_app_with_calc`, enable Email/Password Authentication, download `google-services.json`, and place it in `app/`.

`app/google-services.example.json` documents the expected structure but is not connected to a real Firebase project.

## Run and test

After adding your Firebase configuration, open the project in Android Studio and run the `app` configuration.

```bash
./gradlew test
```

On Windows, use `gradlew.bat test`. The sanitized source was verified successfully using a non-secret placeholder configuration.
