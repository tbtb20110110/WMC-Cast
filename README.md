# WMC Cast

WMC Cast is a LAN casting receiver for Android TV, with companion senders planned for Android, iOS and Windows.

## Current milestone

- Android TV receiver application skeleton
- Boot-time foreground service
- LAN receiver discovery foundation
- GitHub Actions APK build

## Device target

Initial target: Haier HRA962X2_2G_ALI6G_A (Android 9, ARMv7).

> Protocol compatibility is being implemented and validated in stages. AirPlay mirroring and Miracast receiver support are not claimed until tested on hardware.

## Build

Pushes to `main` trigger the Android APK workflow. Download the APK from the workflow run artifacts.
