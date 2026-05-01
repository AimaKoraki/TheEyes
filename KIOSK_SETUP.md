# Kiosk Mode & Provisioning Guide

To transform the Pixel 7 into a dedicated "Smart Pet," the app must be promoted to **Device Owner**. This prevents users from exiting the app or receiving system notifications.

## Step 1: Preparation
1.  Enable **Developer Options** and **USB Debugging** on your Pixel 7.
2.  Remove **all** Google accounts from the device (Settings > Passwords & Accounts).
3.  Ensure your `AndroidManifest.xml` contains the `PetAdminReceiver` declaration.

## Step 2: Installation
Build and install the APK via Android Studio or ADB:
```bash
adb install app-debug.apk