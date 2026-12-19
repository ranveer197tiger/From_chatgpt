# for_chatgpt

Android helper projects and build workflows.

## Main app: Gmail Assistant

The app with the custom launcher icon is in `GmailAssistantAndroid/`.

It is a lightweight signup-session helper:
- Opens Google's official account signup page.
- Tracks signup sessions and locally completed signups.
- Keeps the screen awake during an active session.
- Does **not** create accounts automatically, fill or submit Google's form, solve CAPTCHAs, or bypass verification.

### Download the APK

There is currently no APK attached to a GitHub Release. Download the build artifact from GitHub Actions:

1. Open [Build Gmail Assistant APK](https://github.com/ranveer197tiger/From_chatgpt/actions/workflows/build-gmail-assistant.yml).
2. Open the latest successful run.
3. Scroll to **Artifacts** and download `GmailAssistant-debug-apk`.
4. Extract the downloaded ZIP; install `app-debug.apk` on Android.

A build that is queued or still running will not have a downloadable artifact yet.

### Build locally

Open `GmailAssistantAndroid/` in Android Studio and build the debug APK, or run:

```sh
gradle -p GmailAssistantAndroid :app:assembleDebug
```

Output:

```
GmailAssistantAndroid/app/build/outputs/apk/debug/app-debug.apk
```

## Other Android projects

This repository also contains separate earlier/helper projects. They are not the same APK as Gmail Assistant:

- `android-helper/` — Gmail Maker Helper; generates username/password suggestions and opens Google's signup page.
- `gmail-maker/` — another Gmail Maker prototype.

Each project has its own Gradle build and workflow. Do not mix their APK artifacts.

## Other project

The repository also contains the separate Minecraft Fabric project in the repository root and `aim-bot/`. Those are unrelated to the Android Gmail Assistant app.

## Safety and privacy

Google controls username availability and account verification. Complete verification and submit the signup form yourself. Never share your Google password or verification codes with third-party apps.
