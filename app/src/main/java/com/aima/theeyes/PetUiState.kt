package com.aima.theeyes

data class PetUiState(
    val targetGazeX: Float = 0.5f,
    val targetGazeY: Float = 0.5f,
    val emotion: PetEmotion = PetEmotion.IDLE
)

enum class PetEmotion {
    IDLE,
    TRACKING,
    BLINKING,
    SEARCHING
}
