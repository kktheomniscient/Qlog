Role: You are an Expert Android Developer specializing in modern Jetpack Compose and Room Database architecture.

Project Context:
I am building a lightning-fast "Time and Money Tracker" Android app. It is triggered instantly via a background Accessibility Service when I press a physical hardware button on my phone.

App Structure:
The app has exactly 2 screens:

Input Form (Default Screen): A fast "Quick Settings" style overlay or Bottom Sheet to log data. It must have a button to navigate to the View Data screen.

View Data Screen: A full-screen or large bottom sheet UI to view historical data, grouped by Day.

Tech Stack:

UI: Jetpack Compose (Material 3) + Compose Navigation

Database: Room (Local SQLite)

Architecture: MVVM (Model-View-ViewModel) with Kotlin Coroutines/Flow

Build System: Gradle Kotlin DSL (KTS)

Please write the code for this app step-by-step, following this exact implementation plan:

Phase 1: Database Layer (Room)

Create a TrackerEntity data class. Since Time and Money have different fields, make a unified table with nullable fields based on the type:

id (PrimaryKey, auto-generate)

type (Enum: TIME or MONEY)

timestamp (Long - exact time of entry, used to group data by day)

Money Fields: amount (Double?), paymentMode (Enum: CASH or ONLINE?)

Time Fields: hourBlock (String?, e.g., "09:00 - 10:00"), activity (String?)

Create a TrackerDao with: insertLog(), and getAllLogs() returning a Flow<List<TrackerEntity>> ordered by timestamp descending.

Create the TrackerDatabase and a TrackerRepository.

Phase 2: State Management (ViewModel)

Create a TrackerViewModel.

Form State: Manage states for selectedType (Time/Money), amount, paymentMode, hourBlock, and activity.

View State: Create a Kotlin Flow that collects getAllLogs() from the repo and maps it into a grouped data structure (e.g., Map<LocalDate, List<TrackerEntity>>) so the UI can easily display data day-by-day.

Create a function to save the entry and clear the form.

Phase 3: The Input Form UI (Jetpack Compose)

The main screen is a quick-input Card/Bottom Sheet.

Top Segmented Button / Toggle: Select "Time" or "Money".

If Money is selected UI: Show a numeric text field for Amount, and a toggle/row for Payment Mode (Cash/Online).

If Time is selected UI: Show a dropdown or text field for the 1-Hour Block, and a text field for the Activity description.

A "Save" button. Critical UX: When Save is pressed, save the data and trigger an Activity finish() to instantly close the app.

A "View History" button to navigate to the 2nd page.

Phase 4: The Data View UI (Jetpack Compose)

A LazyColumn to display the history.

Group by Day: Each Day should be its own section/card (e.g., "May 1, 2026"). Days are completely independent.

Inside a Day section, split the view into two sub-lists: "Money Spent" (showing Amount + Mode) and "Time Logged" (showing Hour block + Activity).

Instructions for the AI:
Do not give me everything in one massive block of code. Please start by giving me the Gradle dependencies I need to add for Room and Compose Navigation, and then write the code for Phase 1 (The Database). Wait for me to confirm before moving to Phase 2.