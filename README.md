# 🏥 Offline Campus First-Aid Assistant (GNIOT First Aid)

[![Repository](https://img.shields.io/badge/GitHub-OFFLINE--CAMPUS--FIRST--AID--ASSISTANT-blue?logo=github)](https://github.com/creature3674/OFFLINE-CAMPUS-FIRST-AID-ASSISTANT)
[![Platform](https://img.shields.io/badge/Platform-Android%207.0%2B%20(API%2024)-green?logo=android)](https://developer.android.com)
[![Language](https://img.shields.io/badge/Language-Kotlin-purple?logo=kotlin)](https://kotlinlang.org)
[![UI](https://img.shields.io/badge/UI-Jetpack%20Compose%20%7C%20Material%203-teal)](https://developer.android.com/jetpack/compose)

An offline-first Android application developed for the **Greater Noida Institute of Technology (GNIOT)** campus as part of the **Innovation & Design Thinking Lab (AID 151)** curriculum (Session 2026–2027) under Dr. A.P.J. Abdul Kalam Technical University (AKTU).

**GNIOT First Aid** brings step-by-step emergency first-aid guidance, one-tap 112 SOS & campus ambulance calling, a real-time GPS SOS beacon, campus clinic appointment booking, an AI Doctor Assistant, and an AES-256-GCM encrypted Medical ID into one application—ensuring critical guidance stays accessible even in zero-signal campus zones.

---

## 📋 Table of Contents
- [Key Features](#-key-features)
- [System Architecture](#-system-architecture)
- [Data Storage & Tech Stack](#-data-storage--tech-stack)
- [Security & Privacy](#-security--privacy)
- [Repository Structure](#-repository-structure)
- [Getting Started](#-getting-started)
- [Team Members & Contributions](#-team-members--contributions)
- [Academic & Institutional Details](#-academic--institutional-details)
- [Disclaimer](#-disclaimer)

---

## ✨ Key Features

The application is organized into **four core tabs** (`Dashboard`, `First Aid`, `Campus Clinic`, `Medical ID`) alongside quick-access utility hubs:

1. **Dashboard (1-Tap Emergency SOS & Dispatch)**
   - **One-Tap Calling:** Direct **Call 112 SOS** (plus a persistent floating `112 SOS` button) and **Call Ambulance** dispatch.
   - **Emergency Quick-Triggers:** Dedicated categories for *Medical Emergency*, *Cardiac / Chest Pain*, *Severe Trauma / Bleeding*, *Allergic Anaphylaxis*, and *Campus Lab Incident*.
   - **Real-Time GPS SOS Beacon:** Syncs live user coordinates to Cloud Firestore for first responders.
   - **Nearby Hospital Ambulance Directory:** Displays distance/ETA estimates, ER desk numbers, and direct ambulance dial buttons for nearby facilities:
     - Govt. Institute of Medical Sciences (GIMS) — `108` / `+911202341738`
     - Fortis Hospital Greater Noida — `+911204300280` / `+911204300222`
     - Yatharth Super Speciality Hospital — `+919582833333` / `+918800447777`
     - GNIOT Campus Medical & First-Aid Center — `+911202328215` / `+911202328214`

2. **First Aid & Dr. GNIOT AI Doctor Assistant**
   - **Seven Offline Life-Saving Protocols:** Step-by-step illustrated checklists aligned with AHA / Red Cross standards (including *Cardiac Arrest [CPR & AED]*, *Severe Bleeding Control*, *Choking*, and *Burns*) stored locally in a Room database for zero-network reliability.
   - **AI Doctor Assistant (`Dr. GNIOT Advanced AI`):** Powered by the Gemini API to offer multi-specialty triage guidance (*Emergency & CPR Triage*, *Differential Symptom Analyzer*, *Blinkit Rx & Dosage Guide*, *GNIOT Doctor Matcher*) tailored to the patient's **AVPU** state (*Alert*, *Verbal*, *Pain*, *Unresponsive*).

3. **Campus Clinic & Blinkit Pharmacy**
   - **Doctor Appointment Booking:** Schedule and track visits with GNIOT Campus Clinic physicians (e.g., *Dr. Ananya Verma, Block B - Room 101*) across *General Medicine*, *Sports & Ortho*, *Mental Wellness*, *Dental & ENT*, and *Emergency Triage*.
   - **1-Click Blinkit Medicine Links:** Direct integration with Blinkit Pharma (GNIOT Gate 1 & Hostels) for rapid delivery of essentials like *Paracetamol 650mg (Dolo)*, *ORS Electrolyte Pack*, *Cetirizine 10mg*, *Betadine Antiseptic + Gauze*, and *Burnol / Silverex Cream*.

4. **Encrypted Responder Medical ID**
   - Keeps critical emergency info (*Blood Group* and *Known Allergies*) visible to first responders while locking sensitive medical history, medications, and clinical notes behind **BiometricPrompt** (fingerprint/face unlock).
   - **Responder Break-Glass Access:** Enables emergency responder access with mandatory audit logging.

5. **Themes & QR Direct Download Hub**
   - Supports **Light, Dark, and High-Contrast** themes for readability under stress.
   - Built-in **Founders & QR Direct Download Hub** with a scannable QR code and direct shareable link for instant device distribution.

---

## 🏗️ System Architecture

The application implements a layered **MVVM + Repository** architecture:┌─────────────────────────────────────────────────────────┐
│             UI Layer (Jetpack Compose & M3)             │
├─────────────────────────────────────────────────────────┤
│         ViewModel (Screen State & User Actions)         │
├─────────────────────────────────────────────────────────┤
│        Repository (Single Source of Truth Layer)        │
└───┬─────────────────┬─────────────────┬─────────────┬───┘
│                 │                 │             │
▼                 ▼                 ▼             ▼
┌────────┐      ┌───────────┐     ┌───────────┐ ┌───────────┐
│  Room  │      │ Firebase  │     │Gemini API │ │  Android  │
│Database│      │Auth & DB  │     │(AI Triage)│ │ Services  │
└────────┘      └───────────┘     └───────────┘ └───────────┘


---

## 🛠️ Data Storage & Tech Stack

### Technology Stack
| Technology | Role in the Project |
| :--- | :--- |
| **Kotlin** | Primary programming language |
| **Jetpack Compose & Material 3** | Declarative UI, Compose Navigation, and Light/Dark/High-Contrast themes |
| **Room Database** | Local on-device storage for offline first-aid protocols, hospital directory, and health records |
| **Firebase Authentication** | Sign-in with Google via Android Credential Manager |
| **Cloud Firestore** | Cloud storage for appointments, medical profiles, encrypted health records, and live GPS SOS beacons |
| **Android Keystore & `BiometricPrompt`** | Hardware-backed AES-256-GCM encryption and fingerprint/face unlock |
| **Gemini API (`Gemini 3.5 Flash`)** | Language model powering the AI Doctor Assistant |
| **Target Compatibility** | Android 7.0 (API 24) and above |

### Storage Breakdown
| Data Type | Storage Location | Purpose |
| :--- | :--- | :--- |
| **First-Aid Content** | Local Room Database | Offline life-saving protocols & nearby hospital directory |
| **Health Records** | Cloud Firestore & Room | Personal medical details encrypted with AES-256-GCM |
| **Medical Profile** | Cloud Firestore | Blood group, allergies, and medications for Medical ID |
| **Appointments** | Cloud Firestore | Booking and tracking of campus clinic visits |
| **Location Beacons** | Cloud Firestore | Real-time GPS coordinates shared during an active SOS |

---

## 🔒 Security & Privacy

- **AES-256-GCM Hardware Encryption:** Sensitive health records and Medical ID fields are encrypted using a hardware-backed key managed by the Android Keystore.
- **Biometric & Break-Glass Access:** Locked records require fingerprint or facial authentication via `BiometricPrompt`, while emergency responder break-glass access is logged for accountability.
- **GDPR Article 17 Compliance:** Users can permanently delete their stored health records on request (Right to Erasure).
- **Secret Management:** API keys (`GEMINI_API_KEY`) are excluded from source control and configured via local build secrets.

---

## 📂 Repository Structure

```text
OFFLINE-CAMPUS-FIRST-AID-ASSISTANT/
├── app/                          # Android application source code (Kotlin, Jetpack Compose, Room, Firebase)
├── docs/                         # Project documentation & deliverables
│   └── Project_Report_GNIOT_First_Aid.pdf
├── gradle/                       # Gradle wrapper & dependency configurations
├── .gitignore                    # Excludes local.properties, API keys, and build artifacts
└── README.md                     # Project overview, setup guide, and team credits
