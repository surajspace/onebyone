# PRD 001: OneByOne — Initial Requirements & Product Vision

- **Status:** Draft
- **Created:** 2026-12-29
- **Platform:** Android (Native — Kotlin & Jetpack Compose)
- **Repository:** `surajspace/onebyone`

---

## 1. Overview & Problem Statement

**OneByOne** is a personal Android app for tracking day-to-day activities, routines, and tasks. It is designed to replace a manual Google Sheets tracking workflow with a fast, native mobile experience while keeping the underlying data model simple, portable, and owned entirely by the user.

While built first to solve personal daily tracking needs, the app should be architected cleanly so it can be shared and used by others without requiring custom server infrastructure.

---

## 2. Goals & Non-Goals

### Goals
- Replace day-to-day tracking currently done in Google Sheets with a low-friction Android app.
- Maintain a **simple, clean, easy-to-evolve data model**.
- Support **notifications from day one**.
- Run reliably in the **background with minimal battery consumption**.
- Explore and support **uninterrupted location access** where needed for tracking/automation.
- Keep all cloud data strictly within the **Google ecosystem** (Google Drive / Google apps) — no external third-party backend storage.
- Enable **seamless app updates** as features are continuously added, including across phone upgrades/swaps.
- Design the app so **other users can adopt it** (each user owning their own data in their own Google Drive).

### Nice-to-Have
- **Google Sheets Sync:** Sync tracked data back into a Google Sheet in the user's Google Drive for spreadsheet viewing, ad-hoc analysis, or backup.

### Non-Goals (for MVP)
- Custom hosted backend servers or third-party cloud databases.
- iOS support in the initial phase.
- Social features or multi-user data sharing.

---

## 3. Functional Requirements

### 3.1 Day-to-Day Tracking & Simple Data Model
- Fast entry and review of daily tracked items (evolving from the original `onebyone` concept of daily task/goal tracking).
- Local-first storage so the app works instantaneously and offline.
- Clean, normalized relational schema that maps naturally to tabular/spreadsheet data and supports future feature additions without painful migrations.

### 3.2 Notifications (Day One)
- First-class notification support from the initial release (Android 13+ `POST_NOTIFICATIONS` permission handling and structured Notification Channels).
- Timely reminders and prompts that work reliably even when the app is not open.

### 3.3 Always-On, Low-Battery Background Execution
- Background tasks must survive app closure, device Doze mode, and reboots while minimizing battery drain.
- Use Android-native scheduling primitives (`WorkManager` for deferrable/periodic tasks and sync; `AlarmManager` where exact timing is required).

### 3.4 Uninterrupted Location Access (Exploration)
- Evaluate and implement reliable background location capabilities suitable for the chosen tracking use cases:
  - **Low-battery approach (preferred default):** Geofencing + balanced-power `FusedLocationProviderClient` for place-based triggers and tagging.
  - **Continuous tracking (if required):** `ACCESS_BACKGROUND_LOCATION` paired with a location Foreground Service (accounting for Android OS notification requirements and Google Play policy review).

### 3.5 Google-Only Storage & Optional Sheets Sync
- No external non-Google storage services.
- Local on-device database as the primary source of truth, backed up/synced to the user's own Google Drive.
- *(Nice-to-have)* Two-way or one-way sync to a user-owned Google Sheet via Google Drive (`drive.file` scope) and Google Sheets APIs.

### 3.6 Continuous Iteration, Updates & Portability
- Straightforward build and release pipeline so new features can be shipped frequently.
- Easy installation and automatic updates on the current phone and seamless restoration when switching to a new phone.
- Public/shared distribution readiness (e.g., Google Play Console Internal/Closed track → Production, or automated CI builds via GitHub Actions).

---

## 4. Proposed Technical Architecture (Draft)

| Layer | Proposed Choice | Rationale |
| :--- | :--- | :--- |
| **Language & UI** | Kotlin + Jetpack Compose (Material 3) | First-class support for Android background APIs, modern declarative UI. |
| **Local Data Store** | Room (SQLite) | Simple relational model, offline-first, predictable migrations, maps cleanly to Sheets. |
| **Background Work** | WorkManager + AlarmManager | Battery-efficient, Doze-aware, reliable across restarts. |
| **Notifications** | NotificationCompat + Channels | Native Android notification support from day one. |
| **Location** | FusedLocationProvider + Geofencing | Best accuracy-to-battery ratio on Android. |
| **Cloud / Backup** | Google Sign-In + Drive / Sheets API | Zero server cost, Google-only storage, user-owned data for multi-user scalability. |
| **Design** | Figma + Material 3 | Visual screen design in Figma, direct handoff to Compose. |
| **CI/CD & Updates** | GitHub Actions + Play Console / Firebase App Distribution | Automated signed builds and frictionless updates across devices. |

---

## 5. Open Questions (To Define Next)

1. **Tracking Primitives:** What exact items are being tracked daily? (e.g., binary checkboxes, numeric counts, durations, text notes, expenses, or custom user-defined trackers?)
2. **Location Use Cases:** What should uninterrupted location access power? (e.g., auto-logging place visits like gym/office, location-based reminders, tagging entries with location, or continuous location history?)
3. **Notification Flows:** What notifications are needed on day one? (e.g., fixed-time daily reminders, location-triggered nudges, missed-item summaries?)
4. **Core MVP Screens:** What are the 3–5 essential screens to design in Figma first?
5. **Sync Direction:** Should Google Sheets sync be one-way export (App → Sheet) or two-way (edits in Sheet reflect in App)?
