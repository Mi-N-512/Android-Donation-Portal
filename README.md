<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/banner-dark.png">
    <img src="docs/images/banner-light.png" width="820" alt="Donation Portal: An Android/Kotlin prototype for a donation portal with Firebase email/password registration and login.">
  </picture>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-3ddc84?logo=android&logoColor=white" alt="Android">
  <img src="https://img.shields.io/badge/Kotlin-7f52ff?logo=kotlin&logoColor=white" alt="Kotlin">
  <img src="https://img.shields.io/badge/Firebase-6e7681?logo=firebase&logoColor=white" alt="Firebase">
</p>

<p align="center">
  <a href="#see-it-in-action">See it in action</a> ·
  <a href="#main-features">Features</a> ·
  <a href="#build-and-run">Build and run</a>
</p>

An Android/Kotlin prototype for a donation portal with Firebase email/password registration and login.

## See it in action

<table>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/home.png" width="240" alt="Welcome: Register or log in."></td>
    <td align="center" width="50%"><img src="docs/screenshots/register.png" width="240" alt="Register: Create an account with an email and password."></td>
  </tr>
  <tr>
    <td align="center"><b>Welcome.</b> Register or log in.</td>
    <td align="center"><b>Register.</b> Create an account with an email and password.</td>
  </tr>
  <tr>
    <td align="center" width="50%"><img src="docs/screenshots/login.png" width="240" alt="Login: Sign in with the same details."></td>
    <td align="center" width="50%"><img src="docs/screenshots/dashboard.png" width="240" alt="Dashboard: Donations, calculator, history and logout buttons. Only the layout is there so far; the buttons do nothing yet."></td>
  </tr>
  <tr>
    <td align="center"><b>Login.</b> Sign in with the same details.</td>
    <td align="center"><b>Dashboard.</b> Donations, calculator, history and logout buttons. Only the layout is there so far; the buttons do nothing yet.</td>
  </tr>
</table>

<details>
<summary><b>About these pictures</b></summary>

- The pictures come from the real app, running on an Android emulator.
- These builds use the placeholder Firebase settings, so the pictures show the screens only. Signing in and live data need your own Firebase project.
- The dashboard normally opens after a login, so it was opened directly for its picture.

</details>

## Main features

- Presents a landing screen with Register and Login choices.
- Creates accounts with Firebase Authentication.
- Signs existing users in and opens a dashboard after successful authentication.
- Provides dashboard placeholders for donations, a calculator, history, and logout.

The dashboard buttons are visual placeholders; donation processing, calculations, history storage, and logout behavior are not implemented.

## Build and run

### Firebase setup

The original Firebase configuration was intentionally excluded because it contained a project API key. Create or select a Firebase Android app with package name `com.world.donations_app_with_calc`, enable Email/Password Authentication, download `google-services.json`, and place it in `app/`.

`app/google-services.example.json` documents the expected structure but is not connected to a real Firebase project.

### Run and test

After adding your Firebase configuration, open the project in Android Studio and run the `app` configuration.

```bash
./gradlew test
```

On Windows, use `gradlew.bat test`. The sanitized source was verified successfully using a non-secret placeholder configuration.

<details>
<summary><b>Technical notes</b></summary>

### Technology

- Kotlin and Android Views
- Firebase Authentication
- AndroidX Credentials dependencies
- Android Gradle Plugin 8.8.2
- Minimum Android SDK 28; compile/target SDK 35

</details>
