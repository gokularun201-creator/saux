# Google Play Store Compliance Notes

This document summarizes the fixes for Issue #7 (`mjmirza/app-store-compliance` blockers):

1. **`GOOGLE-PERM-SMS-CALLLOG` (`RECEIVE_SMS`)**
   - Removed `<uses-permission android:name="android.permission.RECEIVE_SMS"/>` from `decompiled/resources/AndroidManifest.xml`.
   - Updated `SmsLoginRuntime.permitted()` to return `false` and `SmsLoginSettingsScreenKt` so `android.permission.RECEIVE_SMS` is never requested at runtime.

2. **`GOOGLE-PERM-ACCESSIBILITY-MISUSE` (`AccessibilityService`)**
   - Added `PermissionDisclosure.showAccessibilityDisclosure()` in `decompiled/sources/com/wangzan101/mika/ui/PermissionDisclosure.java`.
   - Wired prominent in-app `AlertDialog` disclosure before opening `android.settings.ACCESSIBILITY_SETTINGS` in both `MainActivity.java` and `CallNumberRuleEditorKt$CallNumberRuleEditor$1$1$1$2$1$2.java`.

3. **`ANDROID-USER-DATA-DISCLOSURE`**
   - Provided `PermissionDisclosure.showPermissionDisclosure()` for prominent in-app disclosure before sensitive permission flows.
   - Documented all sensitive permissions and data flows in `PRIVACY_POLICY.md`.

4. **`GOOGLE-MISSING-PRIVACY-POLICY`**
   - Added `PRIVACY_POLICY.md` at repository root.
   - Added `MikaLinks.PRIVACY_POLICY` (`https://github.com/Arvindvincentz/mika-phone/blob/main/PRIVACY_POLICY.md`) and surfaced the Privacy Policy URL in `about_data_note` (`decompiled/resources/res/values/strings.xml`).
