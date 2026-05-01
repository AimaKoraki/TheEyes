package com.aima.theeyes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.aima.theeyes.ui.theme.TheEyesTheme
import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import androidx.activity.viewModels
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import java.util.concurrent.Executors
import com.google.mediapipe.framework.image.BitmapImageBuilder

class MainActivity : ComponentActivity() {
    private val viewModel: PetViewModel by viewModels()
    private lateinit var faceLandmarkerHelper: FaceLandmarkerHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Setup Kiosk Mode
        val dpm = getSystemService(Context.DEVICE_POLICY_SERVICE) as DevicePolicyManager
        val adminName = ComponentName(this, PetAdminReceiver::class.java)

        if (dpm.isDeviceOwnerApp(packageName)) {
            dpm.setLockTaskPackages(adminName, arrayOf(packageName))
            startLockTask() // This traps the app on screen
        }

        // 2. Set the UI
        setContent {
            PetScreen(viewModel)
        }

        // 3. Initialize Camera (Hidden)
        setupCamera()
    }

    private fun setupCamera() {
        faceLandmarkerHelper = FaceLandmarkerHelper(context = this) { result ->
            viewModel.onFaceDetected(result)
        }

        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)
        cameraProviderFuture.addListener({
            val cameraProvider = cameraProviderFuture.get()

            val imageAnalysis = ImageAnalysis.Builder()
                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                .build()

            val executor = Executors.newSingleThreadExecutor()
            imageAnalysis.setAnalyzer(executor) { imageProxy ->
                val bitmap = imageProxy.toBitmap()
                val mpImage = BitmapImageBuilder(bitmap).build()
                faceLandmarkerHelper.detect(mpImage)
                imageProxy.close()
            }

            val cameraSelector = CameraSelector.DEFAULT_FRONT_CAMERA

            try {
                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(
                    this, cameraSelector, imageAnalysis
                )
            } catch (exc: Exception) {
                // Ignore for boilerplate
            }
        }, ContextCompat.getMainExecutor(this))
    }
}