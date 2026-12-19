# Gmail Maker Helper (Android)

A lightweight Android companion app that generates a suggested Gmail username and a strong random password, then opens Google's official signup page.

## Build
Open this folder as an Android Gradle project, or run:
`gradle assembleDebug`

The APK is produced at `app/build/outputs/apk/debug/app-debug.apk`.

## Important limits
- This app is a helper, not an account-creation bot.
- It does not automate Google's signup form or submit account creation.
- CAPTCHA and phone verification must be completed by the user.
- It does not bypass Google's anti-abuse checks.
- Google decides whether a username is available and whether signup can proceed.
