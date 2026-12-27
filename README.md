# MILITARY FIT

A native Kotlin + Jetpack Compose fitness companion for Android, with a tactical black / army-green / khaki interface.

## Included in the current build

- Today dashboard with the 56 kg starting point, 60 kg milestone, and estimated daily food targets (about 2,650 kcal and 100 g protein).
- Seven-day beginner home-training plan: five strength days, one active-recovery day, and one rest day.
- Seven-day affordable Kenyan meal suggestions using familiar foods such as eggs, milk, oats, ugali, beans, ndengu, githeri, omena, sukuma wiki, rice, potatoes, groundnuts and yoghurt.
- Progress screen with locally saved current weight, dated weight check-ins, completed-workout count, and recent completion dates.
- Daily 05:00 local-time training reminder, notification permission handling, and reboot rescheduling.
- Custom adaptive launcher icon.

## Build an APK

The GitHub Actions workflow **Build MILITARY FIT APK** runs on pushes to `main` and can also be started manually.

1. Open the repository's **Actions** tab.
2. Select the latest successful **Build MILITARY FIT APK** run.
3. Download the `military-fit-debug-apk` artifact.
4. Extract the ZIP and install `app-debug.apk` on your Android phone. Android may ask you to permit installs from the file manager or browser used to open the APK.

## Important limitations before production release

- Exercise illustrations are currently vector artwork, not the requested real photographic demonstrations.
- Meal suggestions are examples, not laboratory-verified 2,650 kcal / 100 g menus; actual energy and protein depend on serving sizes and food preparation.
- Progress data is stored locally on this device and is not cloud-synced.
- The debug APK has not been physically installed and tested on the Infinix HOT 50 Pro yet.
- Reminder delivery can be affected by Android battery settings and is not guaranteed at the exact minute.

## Training and nutrition safety

This is general fitness guidance, not official military training or medical care. Start with controlled form, warm up, rest between sets, and stop if you feel pain. The calorie and protein targets are estimates and should be adjusted using appetite and weekly weight trends. If low body weight is unintentional or weight is falling, seek a health check.


## Bundled photograph sources

The build workflow downloads the following photographs into Android resources before packaging, so they are available offline after installation: Pexels push-up photo (https://www.pexels.com/photo/man-doing-push-ups-4162494/); BodySpec squat photo (https://www.bodyspec.com/blog/post/the_ultimate_10000_steps_a_day_guide); Business Insider plank photo (https://www.businessinsider.com/exercise-moves-for-summer-fitness-2018-5); PTPioneer lunge photo (https://commons.wikimedia.org/wiki/File:Girl_doing_lunges.jpg, CC BY 2.0); CTO-AM marching photo (https://cto-am.com/rehabilitacion-cadera.php); Ugali and sukuma wiki photo by Paresh Jai (https://commons.wikimedia.org/wiki/File:Ugali_%26_Sukuma_Wiki.jpg, CC BY 2.0); githeri photo by Mukuba (https://commons.wikimedia.org/wiki/File:Githeri.jpg, CC BY-SA 4.0); chapati and beans meal photo (https://www.pexels.com/photo/white-rice-on-white-and-red-floral-ceramic-plate-7351644/, Pexels free license).


Build update: exercise demonstrations use photographic sources, and Kenyan meal photos are bundled offline in the Nutrition tab. The GitHub Actions workflow downloads the meal photo assets before packaging the APK.
