# Matru-Sneh Health

Matru-Sneh Health is an offline-first rural maternal healthcare assistant built with Kotlin, Jetpack Compose, MVVM, Room, WorkManager, Navigation Compose, Material 3, ViewModel, StateFlow, and repositories.

## Project Structure

```text
MatruSnehHealth/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── app/
    ├── build.gradle.kts
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/mindmatrix/matrusneh/
        │   ├── MainActivity.kt
        │   ├── MatruSnehApp.kt
        │   ├── MatruSnehContainer.kt
        │   ├── data/local/
        │   │   ├── KickRecord.kt
        │   │   ├── KickRecordDao.kt
        │   │   ├── MatruSnehDatabase.kt
        │   │   ├── NutritionRecord.kt
        │   │   ├── NutritionRecordDao.kt
        │   │   ├── ReminderDao.kt
        │   │   └── ReminderData.kt
        │   ├── data/repository/
        │   │   ├── KickRepository.kt
        │   │   ├── NutritionRepository.kt
        │   │   ├── ReminderRepository.kt
        │   │   └── SettingsRepository.kt
        │   ├── domain/
        │   │   ├── DangerSign.kt
        │   │   └── FoodItem.kt
        │   ├── navigation/
        │   │   ├── MatruSnehNavGraph.kt
        │   │   └── Routes.kt
        │   ├── notification/
        │   │   └── ReminderScheduler.kt
        │   ├── ui/components/
        │   │   ├── InfoCard.kt
        │   │   ├── MatruSnehLogo.kt
        │   │   └── MatruSnehScaffold.kt
        │   ├── ui/screens/
        │   │   ├── DangerSignsScreen.kt
        │   │   ├── HomeScreen.kt
        │   │   ├── KickCounterScreen.kt
        │   │   ├── NutritionScreen.kt
        │   │   ├── ReminderScreen.kt
        │   │   ├── SettingsScreen.kt
        │   │   └── SplashScreen.kt
        │   ├── ui/theme/
        │   │   ├── Color.kt
        │   │   ├── Theme.kt
        │   │   └── Type.kt
        │   ├── ui/viewmodel/
        │   │   ├── KickCounterViewModel.kt
        │   │   ├── MatruSnehViewModelFactory.kt
        │   │   ├── NutritionViewModel.kt
        │   │   ├── ReminderViewModel.kt
        │   │   └── SettingsViewModel.kt
        │   └── worker/
        │       └── CheckupReminderWorker.kt
        └── res/
            ├── drawable/
            ├── values/
            │   ├── strings.xml
            │   └── styles.xml
            └── values-night/
                └── styles.xml
```

## Implemented Features

- Splash screen with app logo and automatic Home navigation.
- Home dashboard with greeting, pregnancy week tracker, quick access cards, and bottom navigation.
- Debounced kick counter with Room persistence, daily count, weekly count, and daily stats.
- Nutrition checklist for ragi, greens, pulses, milk, and fruits, saved locally in Room.
- Check-up reminder date picker with countdown and WorkManager notifications.
- Danger signs screen with red alert UI and immediate medical advice.
- Settings screen with dark mode, Kannada placeholder toggle, and About section.

## How To Run

1. Open Android Studio.
2. Choose **File > Open** and select `D:\Downloads\Files\Documents\New project`.
3. Let Gradle sync download dependencies.
4. Run the `app` configuration on an emulator or Android device.

If you add a Gradle wrapper, the command-line build is:

```powershell
.\gradlew.bat :app:assembleDebug
```

## Testing Notifications

1. Run the app on Android 13 or newer and allow notification permission.
2. Open **Reminders**.
3. Select a check-up date within the next 3 days.
4. WorkManager will show a notification when its scheduled work runs.
5. For faster manual testing, use Android Studio **App Inspection > Background Task Inspector** to run the `daily_checkup_reminder` worker.
