package com.gerardo.ecommerceappmvvm.presentation.util

import android.graphics.Bitmap
import android.net.Uri
import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlin.coroutines.resume
import kotlinx.coroutines.delay
import kotlinx.coroutines.suspendCancellableCoroutine

class ResultingActivityHandler {
    private var pendingContent by mutableStateOf<(@Composable () -> Unit)?>(null)

    suspend fun takePicturePreview(maxTry: Int = 10, millis: Long = 200): Bitmap? = request(
        contract = ActivityResultContracts.TakePicturePreview(),
        maxTry = maxTry,
        millis = millis
    ) { launcher ->
        launcher.launch()
    }

    suspend fun getContent(type: String, maxTry: Int = 10, millis: Long = 200): Uri? = request(
        contract = ActivityResultContracts.GetContent(),
        maxTry = maxTry,
        millis = millis
    ) { launcher ->
        launcher.launch(type)
    }

    suspend fun <I, O> request(
        contract: ActivityResultContract<I, O>,
        maxTry: Int = 10,
        millis: Long = 200,
        launcher: (ManagedActivityResultLauncher<I, O>) -> Unit
    ): O? = suspendCancellableCoroutine { continuation ->
        continuation.invokeOnCancellation {
            pendingContent = null
        }

        pendingContent = {
            val activityLauncher =
                rememberLauncherForActivityResult(
                    contract = contract
                ) { result ->
                    pendingContent = null
                    if (continuation.isActive) {
                        continuation.resume(result)
                    }
                }

            LaunchedEffect(activityLauncher) {
                var tried = 0
                var shouldRetry = true
                while (shouldRetry) {
                    ++tried
                    delay(millis)
                    try {
                        launcher(activityLauncher)
                        shouldRetry = false
                    } catch (_: Exception) {
                        if (tried > maxTry) {
                            shouldRetry = false
                            pendingContent = null
                            if (continuation.isActive) {
                                continuation.resume(null)
                            }
                        }
                    }
                }
            }
        }
    }

    @Composable
    fun handle() {
        pendingContent?.invoke()
    }
}
