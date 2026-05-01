package com.aima.theeyes

import androidx.lifecycle.ViewModel
import androidx.room.util.copy
import com.google.mediapipe.tasks.vision.facelandmarker.FaceLandmarkerResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class PetViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PetUiState())
    val uiState: StateFlow<PetUiState> = _uiState.asStateFlow()

    fun onFaceDetected(result: FaceLandmarkerResult) {
        val landmarks = result.faceLandmarks().firstOrNull() ?: return

        // Calculate the center point of the eyes
        val leftIris = landmarks[468]
        val rightIris = landmarks[473]

        _uiState.update { currentState ->
            currentState.copy(
                targetGazeX = (leftIris.x() + rightIris.x()) / 2,
                targetGazeY = (leftIris.y() + rightIris.y()) / 2,
                emotion = PetEmotion.TRACKING
            )
        }
    }
}