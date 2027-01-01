# Personal Tracking Apps: UI/UX & Product Research Survey for OneByOne

- **Created:** 2027-01-01
- **Purpose:** Market survey of classic, modern, and "Time Since" personal tracking apps to inform OneByOne's UX, screens, and data model.

---

## 1. Old-School / Classic Personal Tracking Apps

These foundational apps established the core interaction and data-model archetypes of personal tracking. Each succeeded by nailing one distinct UX or data-model thesis.

| App | Core Philosophy | Unique UX, Data Model, or Interaction Design |
| :--- | :--- | :--- |
| **Loop Habit Tracker** | Utilitarian, offline-first, open-source Android classic | **Exponential-decay Habit Strength Score** (0–100%) instead of brittle streaks — missing one day slightly dips the score rather than resetting it to zero. **Direct-action notifications** (`Yes` / `No` / `Snooze`) let users log without opening the app. Clean inline 5-day horizontal check-off matrix on the home list so backfilling yesterday takes one tap. |
| **Daylio** | Zero-keyboard micro-journaling | **Two-tap core loop**: pick a 5-point mood icon → tap activity icon chips → done. Eliminates writing fatigue. Popularized the **"Year in Pixels"** 365-day color-coded mood grid and automatic activity-to-mood correlation summaries. |
| **Habitica** | Extrinsic RPG gamification | Splits behavior into **3 distinct data types**: *Habits* (repeatable `+`/`-` actions), *Dailies* (scheduled obligations), and *To-Dos*. Uses a **punitive loss-aversion loop** (missed Dailies deal HP damage to your avatar and your real-life party during boss fights) paired with an in-game gold/reward economy. |
| **Streaks** | Ruthless minimalism & OS integration | **Hard cap of 12 habits** to prevent cognitive overload. Bold, full-color grid of large circular icons that fill via **press-and-hold** (preventing accidental taps). Pioneered **zero-friction automatic completion** via Apple Health and first-class negative habits ("No fast food"). |
| **Way of Life** | Color-coded chain & trend journaling | Famous **3-state semantic color coding** per day: Green (Yes), Red (No), Blue/Grey (Skip) — allowing users to distinguish an intentional skip from a failure. Supports **per-entry inline notes** right from the daily list and a clean horizontal multi-day strip that surfaces weekend vs. weekday drop-offs. |
| **Nomie** | Modular "Quantified Self" dashboard | **Open-ended Tracker Builder** supporting heterogeneous data types on one grid: boolean taps, numeric counters, 1–10 ratings, timers, and `#context` tags. Local-first JSON ownership and side-by-side multi-metric comparison dashboards. |
| **Exist.io** | Passive + active correlation engine | Synthesizes **automated passive streams** (steps, sleep, weather, music, calendar) with **lightweight manual tags/ratings**. Instead of raw charts, its signature UX is **plain-language correlation cards** (*"You sleep 15% worse on days tagged #alcohol"*). |
| **Strides** | Multi-paradigm goal dashboard | Architectural standout: **4 distinct tracker schemas** in one app — *Habit* (Yes/No streak), *Target* (reach X by date), *Average* (maintain rolling average like 7.5h sleep), and *Project* (milestone % complete) — with a single unified "On Track / Behind" pace indicator. |
| **Bearable** | Clinical-adjacent health & symptom logger | **Modular, collapsible daily timeline** (Mood, Energy, Sleep, Symptoms, Meds, Custom Factors) with a granular **1–10 scale** and time-of-day buckets (Pre-morning, Morning, Afternoon, Evening). Empathetic UX lets users hide sections on low-energy days, while powering multi-day lag correlation charts. |
| **TickTick** | Converged GTD + habits | Embeds habits directly inside a full task manager & calendar. Standout UX: **habits can be time-blocked on the calendar**, paired with a **Check-in Log** that prompts a quick reflection/mood note on completion or skip, plus GitHub-style habit heatmaps. |

---

## 2. Latest Trending / Modern Apps (2024–2026)

Modern personal trackers have shifted away from spreadsheet-like grids and punitive streaks toward **tactile micro-interactions, neurodivergent accessibility, editorial aesthetics, and shame-free psychology**.

- **Atoms** *(Official Atomic Habits app, designed with Metalab):* Intentionally caps active habits; weighted **press-and-hold "pebble" mechanics** with haptics; editorial typography and identity-based framing (*"I am becoming a person who..."*).
- **HabitKit:** Makes the **GitHub contribution grid the primary home dashboard** — every habit card *is* its own year-at-a-glance colored tile matrix, plus clean home-screen widgets.
- **Finch:** Emotional companion / zero-shame UX built for anxiety, burnout, and ADHD. Missing a day never resets a scary red counter; gentle affirming copy and soft spring physics deliver low-stakes dopamine.
- **Structured:** **24-hour proportional visual timeline** unifying calendar events, to-dos, and habits where block height scales with duration, plus quick natural-language add.
- **Tiimo:** Neurodivergent-first design solving "time blindness" with **bold color-coded visual countdown timers** and a distraction-free sequential routine runner.
- **How We Feel:** **Progressive disclosure** via a 2D Energy × Pleasantness quadrant before zooming into precise words, immediately paired with 1–2 minute micro-interventions.
- **Tally:** Minimalist "Anything Counter" — ultra-fast `+1` / `-1` numeric tallies, boolean toggles, and simple targets bridging habit apps and quick spreadsheet counters.
- **Productive & Habitify:** Time-of-day routine segmentation (**Morning / Afternoon / Evening** collapsible sections) and **Vacation / Off-Mode** to pause habits without breaking streaks.
- **Stoic:** Monochrome reflective minimalism fusing quantitative check-ins with guided prompts, framing missed days as neutral data points.

---

## 3. "Time Since" / "Last Done" & Decay/Interval Trackers

Apps like **Time Since**, **Days Since**, **Last Time**, **WhenDidI**, **Tody**, and **Sweepy** serve a fundamentally different — and underserved — category of real-life tracking: **irregular, non-daily, and maintenance behaviors** (changing bedsheets, watering plants, calling parents, oil changes, haircuts, deep-cleaning, or abstinence counters).

### The UX Mental Model
- **Elapsed time > consecutive streaks:** Answers *"How long has it been since I last did X?"* and *"How fresh/overdue is it?"*
- **Rolling intervals (no cascading debt):** If you water plants 2 days late, the next 7-day cycle starts from *today*.
- **Two inverse orientations:**
  1. **Maintenance / Freshness (Decay):** 0 days = fresh/good; high elapsed days = stale/overdue (*Changed air filter — 42 days ago*).
  2. **Abstinence / Milestone (Growth):** High elapsed days = positive pride (*Days since last soda — 19 days*).

### Signature Visual & Screen Patterns
1. **The Decay Bar (Tody / Sweepy):** Progress bar or ring starts at **100% full (green/fresh)** right after completion and **drains toward 0%** as days pass (`Green → Amber → Red`). Neglected items float to the top ("Most Urgent" default sort). Sweepy also aggregates tasks into room-level cleanliness rings.
2. **Typography-First Elapsed Cards (Days Since / Time Since / WhenDidI):** Oversized human-readable duration (**"14 days"**, **"3 weeks ago"**) as the visual hero, plus a pinned top hero card.
3. **1-Tap "Happened Again / Reset" + History:** Resets counter to `0` with a haptic pop, refills the bar, and appends the previous interval to a chronological History log (*Average Interval*, *Longest Gap*, *Count This Year*).
4. **Glanceable Widgets:** 1×1/2×1 elapsed badge, 2×2 card with 1-tap reset, and 4×2 list of the top overdue items.

---

## 4. Standout UX Mechanics & Screen Patterns

### Ultra-Low-Friction Logging (< 2 Seconds)
- **Direct-Action Notifications (Loop, TickTick):** Inline `Done`, `+1`, `Skip`, and `Snooze` buttons handled silently via `BroadcastReceiver`/`WorkManager` — zero app launch.
- **Interactive Home Screen Widgets (Jetpack Glance):** Optimistic taps for checkboxes, `+1` steppers, and 1-tap "Time Since" resets.
- **Android Quick Settings Tile (`TileService`):** Pull down shade → tap once from any app or lock screen.
- **Press-and-Hold & Swipe Gestures:** Swipe-right = Done, swipe-left = Skip / Add Note; press-and-hold with haptics for high-intent logging.
- **Contextual Geofence Prompts:** Reusable semantic **Places** (*Home, Gym, Office*) with Arrival/Departure triggers and a **2–3 minute dwell filter** so driving past doesn't fire false nudges.

### Data Visualization & Core Screens
- **Contribution Heatmaps** (HabitKit, TickTick): 12-week or 52-week color-intensity grids.
- **Elapsed-Time / Decay Cards** (Tody, Sweepy, Time Since): Human-readable "X days ago" + depleting freshness bar.
- **Inline Multi-Day Calendar Strip** (Loop, Way of Life): Last 5–7 days as tappable columns on the main list for effortless backfilling.
- **Weekly Frequency Rings / Pips** (Strides, Streaks): Clear visual for "3× per week" targets without showing false "missed" gaps.
- **Plain-Language Insights** (Exist.io, Bearable, Daylio): One-sentence takeaways (*"Average interval: every 9.2 days"*).

### Anti-Burnout & Humane Design
- **Exponential-Decay Strength Score** over brittle all-or-nothing streaks (Loop).
- **"Never Miss Twice"** recovery framing (Atoms).
- **First-class Skip / Pause / Vacation states** (Way of Life, Habitify) so sick days or travel don't register as failure.

---

## 5. Actionable Takeaways for OneByOne

1. **Unified 4-Type Data Model (Maps Cleanly to Room & Google Sheets):**
   - **Check-in (Boolean):** Daily or X-times-per-week habits.
   - **Count / Measure (Numeric):** Tallies or units with `at_least` / `at_most` target direction.
   - **Time Since / Interval (Rolling Decay):** Irregular/maintenance items with optional target interval (or open-ended elapsed counter).
   - **Optional 1-Line Note / Tag on any log:** Replaces the "Notes" column in Google Sheets.
2. **Core Material 3 Screens:**
   - **Home ("Today / Now"):** Filter chips (`All | Due Now | Time of Day | Overdue`), compact M3 cards with 1-tap complete / `+1` / Reset, optional 5-day backfill strip, swipe gestures + haptics.
   - **Item Detail:** Hero metric (Strength % / Elapsed Days / Weekly Ring) + GitHub-style Heatmap + Chronological History Log with average interval stats.
   - **Review / Insights:** Plain-language weekly summaries (most consistent, most overdue).
3. **Day-One Android Superpowers:**
   - Actionable notifications (`Done` / `+1` / `Skip` / `Snooze`) writing directly to Room.
   - Smart "Decay" nudges that only fire when a "Time Since" item crosses its target interval.
   - Jetpack Glance home-screen widgets + Quick Settings tile.
4. **Low-Battery Geofencing:**
   - Saved semantic **Places** (*Home, Gym, Office*) with ≥100–150m radius and 2–3 min dwell filter via `GeofencingClient` (never polling GPS).
5. **Opt-In Google Sheets Mirror:**
   - Local Room DB always works offline; optional Sheets sync mirrors an append-only `Logs` tab (`Timestamp, Date, Item, Type, Value, Unit, Status, Note`) + a `Summary` tab (`Latest Value, Days Since`) so spreadsheet formulas and data ownership stay intact.

---

## 6. Deep Dive: Wheneri (`Wheneri: Task Tracker`)

### What Wheneri Is
- **Platforms:** iOS & Android (`wheneri.app`). No dedicated web/desktop app.
- **Core Premise:** A minimalist, low-pressure routine and "time since" tracker built for **recurring-but-irregular tasks** that don't fit rigid calendars or daily streak apps (bedsheets, watering plants, replacing filters, dentist visits, car maintenance, calling family).
- **Positioning:** Framed around two simple questions — *"When was the last time I did this?"* and *"When should I do it again?"* Explicitly **no-streaks, no-guilt**, local-first, no-account-required, and ad-free. Especially popular with ADHD/neurodivergent users.
- **Business Model:** Free with unlimited tasks and no ads; **Wheneri Pro** (subscription or lifetime) unlocks extras like per-entry notes, category filter pills, and deeper pattern insights.

### Core Features & Data Model
- **Event Types:** Irregular recurring routines/chores, open-ended "days since" logging/quitting (no forced schedule), and upcoming countdowns.
- **Dual-Metric & Adaptive Intervals:** Surfaces both **days since last done** and **days until due again**. Completing late shifts the next due date from the actual completion date (rolling interval), and **adaptive intervals** can adjust cadence based on actual completion history.
- **Rich Entry History:** 1-tap completion, retroactive/future logging, multiple completions per day, optional **duration** tracking, and per-entry **notes** (Pro), plus average repeat interval and occurrence counts.
- **Views & Organization:** Dynamic **Today / Overdue / Upcoming** views, custom categories with filter pills, and templates.
- **Digest-First Reminders:** Configurable **Morning Review**, **Evening Wrap-Up**, and **Weekly Planning** digests alongside per-task due reminders.
- **Widgets & Privacy:** Interactive home/lock screen widgets (iOS & Android), strictly local-first (no cloud sync, manual export/import only).

### Unique UI/UX Ideas
- **The "Two-Number" Glanceable Row:** Shows *"days since"* right next to *"days until"* — grounding the user in both reality and gentle intent without streak pressure.
- **Calendar "Rainbow Rings":** Multi-color ring indicators across calendar days/months to compare patterns across tasks at a glance.
- **Digest Nudges over Alarm Spam:** Bundling reminders into calm morning/evening/weekly digests reduces notification fatigue.

### Strengths, Limitations & Takeaways for OneByOne
- **Borrow for OneByOne:**
  1. **Dual-metric row** (*elapsed time since last done* + *optional next due target*).
  2. **First-class entry notes & optional duration** (making history genuinely useful: *"changed water filter — brand X"*).
  3. **Adaptive cadence insights** (*"you actually do this every ~11 days on average"*) + **calm daily/weekly digest notifications**.
- **Improve Beyond Wheneri:**
  1. **User-owned Google Drive / Sheets sync** (solving Wheneri's #1 user complaint: no cross-device sync).
  2. **Support both rolling (completion-relative) AND fixed-calendar schedules** (so bills/appointments and flexible chores live in one app).
  3. **Keep entry notes & visual history core** rather than paywalled.
