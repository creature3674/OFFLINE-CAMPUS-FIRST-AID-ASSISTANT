# 🏥 Offline Campus First-Aid Assistant (GNIOT First Aid)

[![Download APK](https://img.shields.io/badge/Download_APK-Google_Drive-brightgreen?logo=google-drive)](https://drive.google.com/file/d/11X5mE12Ee7v80v_BzW6E-9CtFw8XwhhV/view?usp=drive_link)
[![Repository](https://img.shields.io/badge/GitHub-OFFLINE--CAMPUS--FIRST--AID--ASSISTANT-blue?logo=github)](https://github.com/creature3674/OFFLINE-CAMPUS-FIRST-AID-ASSISTANT)
[![Platform](https://img.shields.io/badge/Platform-Android%207.0%2B%20(API%2024)-green?logo=android)](https://developer.android.com)
[![Language](https://img.shields.io/badge/Language-Kotlin-purple?logo=kotlin)](https://kotlinlang.org)
[![UI](https://img.shields.io/badge/UI-Jetpack%20Compose%20%7C%20Material%203-teal)](https://developer.android.com/jetpack/compose)

<p align="center">
  <a href="https://github.com/creature3674/OFFLINE-CAMPUS-FIRST-AID-ASSISTANT">
    <img src="docs/repository-qr.png" alt="QR code for the OFFLINE-CAMPUS-FIRST-AID-ASSISTANT repository" width="256">
  </a>
</p>

<p align="center"><strong>Scan to open the GitHub repository</strong></p>

An offline-first Android application developed for the **Greater Noida Institute of Technology (GNIOT)** campus as part of the **Innovation & Design Thinking Lab (AID 151)** curriculum (Session 2026–2027) under Dr. A.P.J. Abdul Kalam Technical University (AKTU).

**GNIOT First Aid** brings step-by-step emergency first-aid guidance, one-tap 112 SOS & campus ambulance calling, a real-time GPS SOS beacon, campus clinic appointment booking, an AI Doctor Assistant, and an AES-256-GCM encrypted Medical ID into one application—ensuring critical guidance stays accessible even in zero-signal campus zones.

> 📲 **Direct App Download (Android APK):** [Download GNIOT First Aid APK from Google Drive](https://drive.google.com/file/d/11X5mE12Ee7v80v_BzW6E-9CtFw8XwhhV/view?usp=drive_link)

---

## 📋 Table of Contents
- [Download & Try the App](#-download--try-the-app)
- [Key Features](#-key-features)
- [System Architecture](#-system-architecture)
- [Data Storage & Tech Stack](#-data-storage--tech-stack)
- [Security & Privacy](#-security--privacy)
- [Repository Structure](#-repository-structure)
- [Getting Started (Build from Source)](#-getting-started-build-from-source)
- [Team Members & Contributions](#-team-members--contributions)
- [Academic & Institutional Details](#-academic--institutional-details)
- [Disclaimer](#-disclaimer)

---

## 📲 Download & Try the App

- **Android APK Installer:** [Download via Google Drive](https://drive.google.com/file/d/11X5mE12Ee7v80v_BzW6E-9CtFw8XwhhV/view?usp=drive_link)
- **Minimum Requirement:** Android 7.0 (API 24) or higher.
- **Installation Note:** Enable *"Install from Unknown Sources"* on your Android device when prompted to install the prototype APK.

---
## 🎓 Project & Submission Details

| Field | Details |
| :--- | :--- |
| **Project Title** | Offline Campus First-Aid Assistant (`GNIOT First Aid`) |
| **Lab / Subject Code** | Innovation & Design Thinking Lab (`AID 151`) |
| **Department** | Department of Applied Sciences / CSE (1st Year) |
| **Course & Section** | B.Tech — Computer Science & Engineering (`Section B2`, Batch 2026–2030) |
| **Project Duration** | 07 September 2026 – 21 November 2026 (Report Date: 23 November 2026) |
| **Under the Guidance of** | **Ms. Vivekta Singh** *(Assistant Professor, CSE 1st Year)* |
| **Dean of 1st Year** | **Dr. B.S. Chauhan** |
| **Institute Address** | Plot No. 7, Knowledge Park-II, Greater Noida, Gautam Buddh Nagar, Uttar Pradesh – 201310 |
| **University Affiliation** | Dr. A.P.J. Abdul Kalam Technical University (AKTU), Lucknow (Approved by AICTE, Delhi) |

### 👥 Submitted By (Group Members — Section B2)

| S. No. | Student Name | Roll No. | Student ID | Section | Role & Key Contributions |
| :---: | :--- | :---: | :---: | :---: | :--- |
| 1 | **Zaid** | `62` | `2601968` | B2 | **Lead Founder & AI Medical Lead** — AI Doctor Assistant, Gemini triage, and cloud sync |
| 2 | **Rahul Raj** | `42` | `2601420` | B2 | **Co-Founder & Emergency Systems Architect** — SOS dispatch, campus architecture, and core navigation |
| 3 | **Roshni Kumari** | `46` | `2601532` | B2 | **Co-Founder & Clinical First-Aid Protocol Director** — Step-by-step instructions and CPR/AED guides |
| 4 | **Pragati Singh** | `36` | `2602001` | B2 | **Co-Founder & Biometric Security Lead** — Biometric security and AES-256-GCM encrypted Medical ID |
| 5 | **Manish Raj** | `29` | `2602332` | B2 | **Co-Founder & GPS Telemetry & Ambulance Lead** — Real-time GPS tracking and one-tap ambulance network |
| 6 | **Yash Kumar** | `09` | `2601440` | B2 | **Co-Founder & Campus Clinic & Pharmacy Lead** — Campus clinic appointments, Blinkit medicine links, and QR distribution |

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

The application implements a layered **MVVM + Repository** architecture:

```text
┌─────────────────────────────────────────────────────────┐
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
🛠️ Data Storage & Tech StackTechnology StackTechnologyRole in the ProjectKotlinPrimary programming languageJetpack Compose & Material 3Declarative UI, Compose Navigation, and Light/Dark/High-Contrast themesRoom DatabaseLocal on-device storage for offline first-aid protocols, hospital directory, and health recordsFirebase AuthenticationSign-in with Google via Android Credential ManagerCloud FirestoreCloud storage for appointments, medical profiles, encrypted health records, and live GPS SOS beaconsAndroid Keystore & BiometricPromptHardware-backed AES-256-GCM encryption and fingerprint/face unlockGemini API (Gemini 3.5 Flash)Language model powering the AI Doctor AssistantTarget CompatibilityAndroid 7.0 (API 24) and aboveStorage BreakdownData TypeStorage LocationPurposeFirst-Aid ContentLocal Room DatabaseOffline life-saving protocols & nearby hospital directoryHealth RecordsCloud Firestore & RoomPersonal medical details encrypted with AES-256-GCMMedical ProfileCloud FirestoreBlood group, allergies, and medications for Medical IDAppointmentsCloud FirestoreBooking and tracking of campus clinic visitsLocation BeaconsCloud FirestoreReal-time GPS coordinates shared during an active SOS🔒 Security & PrivacyAES-256-GCM Hardware Encryption: Sensitive health records and Medical ID fields are encrypted using a hardware-backed key managed by the Android Keystore.Biometric & Break-Glass Access: Locked records require fingerprint or facial authentication via BiometricPrompt, while emergency responder break-glass access is logged for accountability.GDPR Article 17 Compliance: Users can permanently delete their stored health records on request (Right to Erasure).Secret Management: API keys (GEMINI_API_KEY) are excluded from source control and configured via local build secrets.📂 Repository StructurePlaintextOFFLINE-CAMPUS-FIRST-AID-ASSISTANT/
├── app/                          # Android application source code (Kotlin, Jetpack Compose, Room, Firebase)
├── docs/                         # Project documentation & deliverables
│   └── Project_Report_GNIOT_First_Aid.pdf
├── gradle/                       # Gradle wrapper & dependency configurations
├── .gitignore                    # Excludes local.properties, API keys, and build artifacts
└── README.md                     # Project overview, APK download link, setup guide, and team credits
🚀 Getting Started (Build from Source)PrerequisitesAndroid Studio (Ladybug or newer recommended)JDK 17+Physical Android device or emulator running Android 7.0 (API 24) or higherA Firebase project configured with Google Sign-In & Cloud FirestoreA valid Gemini API KeyInstallation & SetupClone the repository:Bashgit clone [https://github.com/creature3674/OFFLINE-CAMPUS-FIRST-AID-ASSISTANT.git](https://github.com/creature3674/OFFLINE-CAMPUS-FIRST-AID-ASSISTANT.git)
cd OFFLINE-CAMPUS-FIRST-AID-ASSISTANT
Add Firebase Configuration:Download google-services.json from your Firebase Console and place it inside the app/ folder.Configure Gemini API Key:Open or create local.properties in the root directory and add your key (ensure local.properties is listed in .gitignore):PropertiesGEMINI_API_KEY=your_gemini_api_key_here
Build and Run:Open the folder in Android Studio, sync Gradle, and deploy to an Android device (recommended to test real phone dialing, GPS telemetry, and biometric unlock).👥 Team Members & ContributionsDeveloped by B.Tech CSE (1st Year) — Section B2 students at GNIOT (Project Duration: 07-Sep-2026 to 21-Nov-2026):Team MemberRoll No.Student IDArea of WorkZaid622601968Lead Founder & AI Medical Lead — AI Doctor Assistant, Gemini triage, and cloud syncRahul Raj422601420Co-Founder & Emergency Systems Architect — SOS dispatch, campus architecture, and core navigationRoshni Kumari462601532Co-Founder & Clinical First-Aid Protocol Director — Step-by-step instructions and CPR/AED guidesPragati Singh362602001Co-Founder & Biometric Security Lead — Biometric security and AES-256-GCM encrypted Medical IDManish Raj292602332Co-Founder & GPS Telemetry & Ambulance Lead — Real-time GPS tracking and one-tap ambulance networkYash Kumar092601440Co-Founder & Campus Clinic & Pharmacy Lead — Campus clinic appointments, Blinkit medicine links, and QR distribution🎓 Academic & Institutional DetailsCourse: B.Tech in Computer Science and Engineering (1st Year, Batch 2026–2030)Subject: Innovation & Design Thinking Lab (AID 151)Project Guide: Ms. Vivekta Singh (Assistant Professor, CSE 1st Year)Dean of 1st Year: Dr. B.S. ChauhanInstitute: Greater Noida Institute of Technology (Engg. Institute), Plot No. 7, Knowledge Park-II, Greater Noida, Gautam Buddh Nagar, Uttar Pradesh – 201310University Affiliation: Dr. A.P.J. Abdul Kalam Technical University (AKTU), Lucknow⚠️ DisclaimerGNIOT First Aid is an academic prototype built for educational and campus emergency-preparedness support. It is not a medical diagnostic tool and cannot replace professional medical assessment or emergency services. The AI Doctor Assistant provides general triage guidance only and may produce incomplete information. In any critical emergency, immediately dial 112 or contact professional medical responders.
