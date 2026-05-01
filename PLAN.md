Role: You are an Expert Android Developer specializing in modern Jetpack Compose and Room Database architecture.

Project Context:
I am building a lightning-fast "Time and Money Tracker" Android app.
Crucial Context: This app does not behave like a normal app. It is triggered instantly via a background Accessibility Service when I press a physical hardware button on my phone. Therefore, the UI must act like a fast "Quick Settings" overlay or a Bottom Sheet. The user should be able to press the physical button, instantly log a time/money entry, hit save, and the app should close itself immediately so they can return to whatever they were doing.

Tech Stack:

UI: Jetpack Compose (Material 3)

Database: Room (Local SQLite)

Architecture: MVVM (Model-View-ViewModel) with Kotlin Coroutines/Flow

Build System: Gradle Kotlin DSL (KTS)

Please write the code for this app step-by-step, following this exact implementation plan:

Phase 1: Database Layer (Room)

Create a TrackerEntity data class. It needs: id (Primary Key, auto-generate), type (Enum: TIME or MONEY), amount (Double), note (String, optional), and timestamp (Long).

Create a TrackerDao interface with functions to insertLog() and getAllLogs() (returning a Flow).

Create the TrackerDatabase abstract class to initialize Room.

Create a simple TrackerRepository to abstract the DAO.

Phase 2: State Management (ViewModel)

Create a TrackerViewModel.

It should manage the UI state for the input screen (currently selected type, entered amount, entered note).

Create a function to save the entry to the database via Coroutines and reset the UI state.

Phase 3: The "Quick Input" UI (Jetpack Compose)

The main screen should look like a sleek Bottom Sheet or a floating Card overlay.

At the top, a toggle switch or two prominent buttons to select between "Time" and "Money".

A large, auto-focused numeric text field for the Amount.

A smaller text field for an optional Note.

A "Save" button.

Critical UX: When "Save" is pressed, the ViewModel should save the data, and the Compose screen should trigger an Activity finish() to immediately close the app.

Phase 4: The History UI (Optional/Later)

A simple list screen (LazyColumn) that reads the Flow from the database and displays past entries, formatted nicely by date.

Instructions for the AI:
Do not give me everything in one massive block of code. Please start by giving me the Gradle dependencies I need to add for Room and Compose Navigation, and then write the code for Phase 1. Wait for me to confirm before moving to Phase 2.