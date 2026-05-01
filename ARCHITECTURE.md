# System Architecture

The project follows a **Reactive Data Flow** to ensure the heavy vision processing does not block the UI thread, maintaining a fluid 60 FPS for eye animations.

## Data Flow Pipeline
1.  **Ingestion:** `CameraX` captures frames at 15 FPS (optimized for thermals).
2.  **Processing:** Frames are passed to `FaceLandmarkerHelper`.
    *   *Optimization:* Execution runs on a background `Executor` using the GPU delegate.
3.  **Analysis:** MediaPipe extracts Iris Landmarks (indices 468 & 473).
4.  **State Update:** The `PetViewModel` calculates the normalized $(X, Y)$ gaze coordinates.
5.  **Rendering:** `PetComponents` (Compose Canvas) observes the `StateFlow` and re-draws the pupils using `animateFloatAsState` for smooth interpolation.

## Module Breakdown
*   **`MainActivity`**: Manages Lifecycle, Kiosk Provisioning, and Permissions.
*   **`FaceLandmarkerHelper`**: Encapsulates the MediaPipe Vision Task engine.
*   **`PetViewModel`**: The state machine for the pet's emotions and gaze coordinates.
*   **`PetComponents`**: Pure UI functions for procedural rendering.

## Performance Considerations
Since this is designed for a Pixel 7, we utilize the **Tensor G2 NPU**. We downsample the camera resolution to **640x480** to reduce the input tensor size, significantly lowering the device temperature during long-running sessions.