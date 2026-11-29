# Privacy Policy for Saux

**Effective Date:** 2026-11-28  
**Package ID:** `com.arvindvincentz.saux`  
**Repository:** https://github.com/gokularun201-creator/saux

## 1. Overview
Saux is a user-configured AI assistant for Android. Saux does **not** operate its own backend servers, does **not** sell or share personal data with third-party advertisers, and stores user settings, credentials, and conversation history locally on your device using Android Keystore / encrypted local storage.

## 2. Data Sent to User-Configured Providers
When you submit a task, voice request, or message, only the content required to fulfill your request (such as messages, screenshots, or voice audio) is sent directly from your device to the AI model or speech provider that **you** configure. Update checks contact GitHub (`https://api.github.com/repos/gokularun201-creator/saux/releases/latest`) or your enabled mirrors.

## 3. Permissions & How They Are Used
Saux requests permissions only when you enable or use the corresponding feature, following prominent in-app disclosure:
- **AccessibilityService (`MikaAccessibilityService`)**: Used solely to read and interact with UI elements on Saux's virtual display (or on your main screen when you explicitly hand off a task).
- **Microphone (`RECORD_AUDIO`)**: Used for voice calls and speech-to-text input when you actively start a voice session.
- **Camera (`CAMERA`) & Photos (`READ_MEDIA_IMAGES`)**: Used only when you attach images or take photos for a task.
- **Location (`ACCESS_FINE_LOCATION` / `ACCESS_COARSE_LOCATION`)**: Used only when a task explicitly requests location context.
- **Contacts (`READ_CONTACTS`) & Calendar (`READ_CALENDAR` / `WRITE_CALENDAR`)**: Used only when you ask Saux to look up contacts or manage calendar events.
- **Phone / Call Handling (`CALL_PHONE`, `READ_PHONE_STATE`, `MANAGE_ONGOING_CALLS`)**: Used only for user-enabled call standby and screening features.

## 4. SMS Permission Removal
`android.permission.RECEIVE_SMS` is **not** requested by Saux.

## 5. Data Retention & Deletion
All local conversation data, credentials, and logs remain on your device and can be cleared or exported at any time from Saux Settings or by uninstalling the app.

## 6. Contact
For privacy questions or issues, open an issue at https://github.com/gokularun201-creator/saux/issues.
