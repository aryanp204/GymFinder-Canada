# GymFinder Canada 🇨🇦

An Android mobile application built with Kotlin and Jetpack Compose for finding, exploring, comparing, and bookmarking gyms across Canada. Developed for college course **PROG3211 – Programming Mobile Applications II**.

---

## 👥 Group Members

| Name | Student ID |
|---|---|
| **Karan Patel** | `8911445` |
| **Aryan Patel** | `8836568` |

**GitHub Repository**: [https://github.com/aryanp204/GymFinder-Canada](https://github.com/aryanp204/GymFinder-Canada)

---

## 🚀 Milestone 3 Overview — Gym Management, Favorites, Comparison & Settings

Milestone 3 completes approximately **80% of overall application functionality** by implementing full Room SQLite database CRUD operations, persistent favorites, side-by-side 2-gym comparison, Jetpack Preferences DataStore, Settings, theme switching (Dark, Light, System), form validation, and database migration (v1 -> v2).

### 🏛️ Architecture & Technologies
- **UI Framework**: Jetpack Compose with Material Design 3
- **Local Persistence**: Room SQLite Database v2 with Migration (v1 -> v2)
- **Preferences**: Jetpack Preferences DataStore
- **Architecture**: MVVM with Repository Pattern
- **State Management**: ViewModel, StateFlow, Coroutines
- **Navigation**: Navigation Compose
- **Validation**: Kotlin Domain Form Validation
- **Language**: Kotlin 2.2.10
- **Min SDK**: API 26 (Android 8.0+)

---

## 🌆 Cities & Gym Records

### Supported Cities (12 Canadian Cities)
1. **Toronto, Ontario** (Default)
2. **Ottawa, Ontario**
3. **Mississauga, Ontario**
4. **Brampton, Ontario**
5. **Hamilton, Ontario**
6. **Kitchener, Ontario**
7. **Waterloo, Ontario**
8. **London, Ontario**
9. **Kingston, Ontario**
10. **Belleville, Ontario**
11. **Vancouver, British Columbia**
12. **Calgary, Alberta**

### Database Seeding & Migration
- **Seeded Records**: 96 initial fictional gyms (8 gyms per city).
- **Dynamic CRUD**: Initial seed dataset expands/shrinks dynamically as users create, edit, or delete gyms.
- **Migration `MIGRATION_1_2`**: Upgrades Room schema from version 1 to 2, adding the `favorites` table with cascade deletion upon gym deletion.

---

## 📱 Implemented Screens & Features in Part 3

1. **Full Gym CRUD Operations**:
   - **Create**: Add new gyms via orange Floating Action Button on Explore screen.
   - **Read**: Observe real-time changes across Home, Explore, Details, Favorites, and Comparison screens.
   - **Update**: Edit existing gym attributes via Gym Details overflow menu.
   - **Delete**: Delete gym with confirmation dialog, cascading deletion from favorites and comparison.

2. **Add / Edit Gym Screen (`GymFormScreen`)**:
   - Reusable form for creation and editing with real-time field validation.
   - Sections for General Info, Membership Pricing (CAD), Details & Contact, Facilities Checkboxes, and Cover Image Selection.
   - Inline field error indicators and Toast notifications.

3. **Persistent Favorites (`FavoritesScreen`)**:
   - `favorites` table foreign-key linked to `gyms`.
   - Heart icons activated across Home, Explore, Details, and Favorites screens.
   - Saved gyms list across all Canadian cities with search, removal, and empty state.

4. **Side-by-Side 2-Gym Comparison (`CompareScreen`)**:
   - Compare up to two distinct gyms side-by-side.
   - Slot selection cards with gym picker dialog searching all database records.
   - Comprehensive comparison matrix highlighting lower prices in green/orange and facility availability checkmarks.

5. **Settings Screen (`SettingsScreen`)**:
   - Accessible via Settings gear icon in Home Screen header.
   - Theme mode selection (Dark, Light, System Default).
   - Location manager with persistent city selection via DataStore.
   - App info, group member details, academic disclaimer, and cloud sync status notice.

6. **Jetpack DataStore Preferences**:
   - Persists selected theme mode (`DARK`, `LIGHT`, `SYSTEM`) and selected city ID (`selectedCityId`) across app restarts.

7. **Multi-Theme Support (Dark, Light, System)**:
   - Dynamic theme switching between dark fitness aesthetic (`#0B0F14`) and high-contrast light theme (`#F5F7FA`).

---

## 🧪 Testing & Verification

- **Unit Tests**:
  - `ExploreSearchFilterTest`: 8 tests passed.
  - `GymFormValidatorTest`: 6 tests passed (validates name, address, description, prices, ratings, email, phone).
  - `CompareLogicTest`: 4 tests passed (slot allocation, duplicate prevention, slot clearing).
  - **Total Unit Tests**: **18 passed, 0 failed**.
- **Room Instrumentation Tests**:
  - `GymDatabaseMigrationTest`: Verifies Migration (v1 -> v2), favorite cascade deletion, and CRUD operations.
- **Build Verification**: `app:assembleDebug` — **BUILD SUCCESSFUL**.

---

## ⚠️ Demonstration Data Disclaimer
GymFinder Canada is an academic demonstration application. Gym listings, membership prices, ratings, contact details, and reviews are fictional and provided for educational purposes only.

---

## 🔮 Roadmap — Milestone 4

- **Part 4 (Milestone 4)**: Firebase Cloud Firestore synchronization, Firebase Authentication, Retrofit REST API integration (Open-Meteo live weather API), and final integration polish.
