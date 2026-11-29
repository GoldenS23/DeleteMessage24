# DeleteMessage 24 Android app (source project)

This is a native Android starter project that captures WhatsApp and WhatsApp Business notification previews locally through Android's NotificationListenerService, and displays them in a local vault. It purges records older than 24 hours when the vault is opened/refreshed.

## Build an APK
1. Install Android Studio on a computer.
2. Open this folder as a project.
3. Allow Gradle sync and install the Android SDK Platform 35 if prompted.
4. Build > Build APK(s).
5. The APK will be under `app/build/outputs/apk/debug/`.

## Setup on your phone
Install the APK, open it, tap **Enable notification access**, select DeleteMessage 24 and grant access. Ensure WhatsApp notification previews are enabled in Android/WhatsApp settings.

## Limitations and privacy
- It captures only content that appears in notification previews after access is granted; it cannot recover messages from before installation/access.
- Android notification access is powerful. Captured data is stored in this app's private local database and not uploaded.
- Notification events do not reliably prove a sender deleted a message; the app does not claim to detect deletions.
- Media content is not recovered; previews may be incomplete, grouped, hidden or suppressed by privacy settings.
- The 24-hour cleanup is applied when the app opens/refreshes. This starter does not use a scheduled background purge.
