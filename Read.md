# Project Eye-O: Intelligent Virtual Pet

An autonomous, vision-aware virtual pet application built for the **Google Pixel 7 (panther)**. This project transforms a mobile device into a dedicated hardware entity using Android's Kiosk Mode and Google MediaPipe for real-time gaze tracking.

## 🚀 Overview
Eye-O doesn't just display a face; it "sees." Using the **Tensor G2's NPU**, the application processes front-facing camera frames to track human presence, adjusting its gaze and emotional state in real-time.

### Key Features
*   **Vision-Driven Interaction:** Real-time iris tracking using MediaPipe Face Landmarker.
*   **Kiosk Lockdown:** Device Owner provisioning to ensure the app is the sole interface.
*   **NPU Optimized:** Leverages GPU/NPU delegates for low-latency ($<30ms$) inference.
*   **Procedural UI:** Vector-based eyes rendered via Jetpack Compose Canvas for organic movement.

## 🛠 Tech Stack
*   **Language:** Kotlin
*   **UI Framework:** Jetpack Compose
*   **Machine Learning:** Google MediaPipe (Vision Tasks)
*   **Camera API:** CameraX (Analysis Use-Case)
*   **Build System:** Gradle (Kotlin DSL)

## 📦 Prerequisites
*   **Device:** Google Pixel 7 (Unmanaged/Factory Reset).
*   **Environment:** Android Studio Ladybug+, API Level 33+.
*   **Assets:** `face_landmarker.task` placed in `app/src/main/assets/`.