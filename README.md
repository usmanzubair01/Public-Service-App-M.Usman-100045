# Public Service App

| Field     | Details                  |
|-----------|--------------------------|
| **Name**  | Muhammad Usman Zubair    |
| **Roll No** | 100045                 |
| **Project** | Public Service App     |

---

## Overview

Public Service App is an Android application designed to provide citizens with quick access to essential public services and emergency contacts in their area. The app focuses on the Burewala, Punjab region and allows users to instantly dial emergency numbers or browse local hospitals and hotels.

---

## Features

- **Emergency Quick Dial** — One-tap calling for:
  - Rescue (1122)
  - Fire Brigade (16)
  - Police (15)
- **Hospitals Directory** — Browse a list of local hospitals with names, addresses, and direct call buttons
- **Hotels Directory** — Browse nearby hotels with contact details
- **Splash Screen** — Branded loading screen on app launch
- **Smooth Navigation** — Slide animations between screens

---

## Project Structure

```
app/src/main/
├── java/com/publicservice/app/
│   ├── activities/
│   │   ├── SplashActivity.java       # Launch/splash screen
│   │   ├── MainActivity.java         # Home screen with service cards & emergency dials
│   │   ├── HospitalsActivity.java    # List of local hospitals
│   │   └── HotelsActivity.java       # List of local hotels
│   ├── adapters/
│   │   └── ContactAdapter.java       # RecyclerView adapter for contact listings
│   └── models/
│       └── ContactItem.java          # Data model for a contact entry
└── res/
    ├── layout/                        # XML layout files for each screen
    ├── drawable/                      # Icons and background drawables
    └── values/                        # Colors, strings, and themes
```

---

## Tech Stack

- **Language:** Java
- **Platform:** Android (min SDK 21 / Android 5.0+, target SDK 34)
- **Build System:** Gradle
- **Libraries:**
  - AndroidX AppCompat
  - Material Components
  - CardView
  - RecyclerView
  - ConstraintLayout
  - CoordinatorLayout

---

## How to Run

1. Clone or download the project.
2. Open the project in **Android Studio**.
3. Let Gradle sync and resolve dependencies.
4. Connect an Android device or start an emulator (Android 5.0+).
5. Click **Run** to build and install the app.

---

## Screenshots / Screens

| Screen | Description |
|--------|-------------|
| Splash | Branded intro screen shown on launch |
| Home | Dashboard with Hospitals, Hotels cards and Emergency dial buttons |
| Hospitals | Scrollable list of local hospitals with call functionality |
| Hotels | Scrollable list of local hotels with call functionality |

---

## Package Name

`com.publicservice.app`

---

## Version

`1.0` (versionCode: 1)
