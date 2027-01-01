<div align="center">

# **S-DRIVE**

### **ZERO-COST // OFFLINE-FIRST // NEO-BRUTALIST CLOUD DRIVE**

[![Windows](https://img.shields.io/badge/WINDOWS-x64-FFE600?style=for-the-badge&logo=windows&logoColor=0A0A0A&labelColor=0A0A0A)](https://github.com/shash-exe/S-DRIVE/releases)
[![Android](https://img.shields.io/badge/ANDROID-APK-FFE600?style=for-the-badge&logo=android&logoColor=0A0A0A&labelColor=0A0A0A)](https://github.com/shash-exe/S-DRIVE/releases)
[![Kotlin](https://img.shields.io/badge/KOTLIN-MULTIPLATFORM-FFFFFF?style=for-the-badge&logo=kotlin&logoColor=0A0A0A&labelColor=0A0A0A)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/COST-100%25_FREE-00FF66?style=for-the-badge&labelColor=0A0A0A)](LICENSE)

</div>

---

## [ 01 // OVERVIEW ]

**S-DRIVE** is a cross-platform cloud drive for **Windows** and **Android** backed by your own private Telegram storage channels. No subscriptions, no paid APIs, and no bloat.

Built with a sharp **Neo-Brutalist UI** — 4dp corners, solid ink borders, hard drop shadows, and high-contrast themes.

---

## [ 02 // FEATURES ]

| MODULE | DESCRIPTION |
| :--- | :--- |
| **MULTI-DRIVE** | Organize and switch across multiple private storage channels |
| **NEO-BRUTALISM UI** | Light (#FFFEF0), AMOLED Dark, and AMOLED Liquid Glass |
| **UNIFIED GALLERY** | Timeline view with **ALL / PHOTOS / VIDEOS / ALBUMS** |
| **STREAMING** | Stream videos and preview images, PDFs, and archives directly |
| **LOCAL-FIRST** | Encrypted offline access, background sync, and zero paid APIs |
| **NATIVE BUILDS** | Standalone Windows .exe + Android .apk from one codebase |

---

## [ 03 // DOWNLOAD ]

Grab the latest builds from **[Releases](https://github.com/shash-exe/S-DRIVE/releases)**:

- **Windows:** Download S-DRIVE-windows-x64.zip -> extract -> run S-DRIVE.exe
- **Android:** Download S-DRIVE.apk -> install on your device (arm64-v8a)

---

## [ 04 // SETUP: GET TELEGRAM API ID & HASH ]

S-DRIVE does not bundle any developer credentials — every user enters their own on first launch.

1. Open **[my.telegram.org](https://my.telegram.org)** and sign in with your Telegram phone number (international format, e.g. +91...).
2. Enter the login code sent to your **Telegram app** (not SMS).
3. Click **API development tools**.
4. Fill out the form:
   - **App title:** S-DRIVE (avoid the word "Telegram" or symbols)
   - **Short name:** sdriveapp (5-32 letters/numbers only, no spaces/hyphens)
   - **Platform:** Desktop or Android
5. Click **Create application**, then copy your numeric **api_id** and **api_hash** into S-DRIVE on first launch.

> **Troubleshooting ERROR:** Turn off VPNs/ad blockers, avoid the word "Telegram" in the title, and try in an incognito window. Keep your api_hash private.

---

## [ 05 // SCREENSHOTS ]

Drop your clean desktop & mobile screenshots into .github/screenshots/ as home.png, gallery.png, and mobile.png, then uncomment:

<!--
<p align="center">
  <img src=".github/screenshots/home.png" width="48%" />
  <img src=".github/screenshots/gallery.png" width="48%" />
</p>
-->

---

## [ 06 // BUILD FROM SOURCE ]

```powershell
# Desktop (run live)
.\gradlew.bat :desktop:run

# Desktop (standalone Windows executable)
.\gradlew.bat :desktop:createDistributable --no-configuration-cache

# Android (debug APK)
.\gradlew.bat :android:assembleDebug
```

> Make sure local.properties points to your Android SDK (sdk.dir=C:\\Android\\Sdk).

---

## [ 07 // AUTHOR ]

Built & maintained by **[SHASH](https://github.com/shash-exe)**.