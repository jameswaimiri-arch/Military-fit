# MILITARY FIT — Android starter project

Native Kotlin + Jetpack Compose Android starter with a tactical black / army-green / khaki interface, four training tiers, a beginner foundation session, a completion counter, and a daily 5:00 AM local-time reminder.

## Build the APK using only an Android phone (free GitHub Actions)

1. Download this ZIP to your phone and extract it. You should see the `MilitaryFit` folder and its files.
2. Sign in or create a free account at https://github.com.
3. In GitHub, create a **new public repository** named `MilitaryFit` (public repositories can use standard GitHub-hosted Actions at no charge within applicable usage limits).
4. Open the new empty repository in Chrome. Use the repository's **Add file → Upload files** option. Upload the *contents inside* the extracted `MilitaryFit` folder, including the hidden `.github` folder and its `workflows/build-apk.yml` file. If your phone's file picker hides `.github`, use GitHub's **Add file → Create new file** and create `.github/workflows/build-apk.yml` with the contents of the included workflow file.
5. Commit the files to the `main` branch. The workflow starts automatically after the commit.
6. In the repository, open **Actions → Build MILITARY FIT APK**. Wait for the run to finish successfully.
7. Open the completed run and find **Artifacts → military-fit-debug-apk**. Download it and extract `app-debug.apk` on your phone.
8. Tap the APK to install. Android may ask you to allow your browser or file manager to install unknown apps. Only allow this for the APK you built and trust.

## Reminder behavior
- Schedules a repeating, inexact Android alarm for 05:00 local device time.
- Android 13+ asks for notification permission at first launch.
- The reminder uses a notification channel and is rescheduled after device reboot.
- Battery optimization and device settings can affect delivery; the reminder is not guaranteed to fire at the exact minute.

## Prototype limitations
This is a starter, not a finished production fitness product. Exercise demonstrations are written form cues; progress currently counts workouts marked complete. Before public release, add richer exercise media, date-based workout history, configurable reminder settings, accessibility review, and device testing. Training is general fitness guidance, not official military training. Stop if you feel pain and scale movements to your ability.
