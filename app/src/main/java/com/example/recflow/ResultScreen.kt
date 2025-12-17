package com.example.recflow

import android.content.Context
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.io.IOException
import android.util.Log

@Composable
fun ResultScreen(uri: Uri?, navController: NavController) {
    val context = LocalContext.current
    var bitmap by remember { mutableStateOf<Bitmap?>(null) }
    var result by remember { mutableStateOf("Processing...") }
    var flowerDetails by remember { mutableStateOf<FlowerInfo?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val flowerClassifier = remember { FlowerClassifier(context) }

    LaunchedEffect(uri) {
        try {
            uri?.let {
                Log.d("ResultScreen", "Processing URI: $it")
                bitmap = loadBitmapFromUri(context, it)
                bitmap?.let { bmp ->
                    // Get detailed flower information
                    flowerDetails = flowerClassifier.classifyWithDetails(bmp)

                    if (flowerDetails != null) {
                        result = "🌸 ${flowerDetails!!.commonName}"
                    } else {
                        // Fallback to basic classification
                        val flowerName = flowerClassifier.classify(bmp)
                        result = "🌸 $flowerName"
                    }
                } ?: run {
                    errorMessage = "Failed to load image"
                }
            } ?: run {
                errorMessage = "No image URI provided"
            }
        } catch (e: Exception) {
            Log.e("ResultScreen", "Error processing image: ${e.message}")
            errorMessage = "Error processing image: ${e.message}"
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when {
            errorMessage != null -> {
                Text(
                    text = "Error: $errorMessage",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.error
                )
            }
            bitmap != null -> {
                Image(
                    bitmap = bitmap!!.asImageBitmap(),
                    contentDescription = "Captured Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))

                Text("Detected Flower: $result", style = MaterialTheme.typography.bodyLarge)

                // Show detailed flower information if available
                flowerDetails?.let { info ->
                    Spacer(modifier = Modifier.height(16.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.Start
                        ) {
                            Text(
                                text = formatFlowerDetails(info),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                lineHeight = 20.sp
                            )
                        }
                    }
                }
            }
            else -> {
                CircularProgressIndicator()
                Text("Loading image...", style = MaterialTheme.typography.bodyMedium)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { navController.popBackStack() }) {
            Text("🔙 Back")
        }
    }
}

// Helper function to format flower details
private fun formatFlowerDetails(flowerInfo: FlowerInfo): String {
    return """
        🔬 Scientific Name: ${flowerInfo.scientificName}
        
        🌱 Growing Season: ${flowerInfo.growingSeason}
        
        🌍 Growing Area: ${flowerInfo.growingArea}
    """.trimIndent()
}

fun loadBitmapFromUri(context: Context, uri: Uri): Bitmap? {
    return try {
        if (Build.VERSION.SDK_INT < 28) {
            @Suppress("DEPRECATION")
            android.provider.MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
        } else {
            val source = ImageDecoder.createSource(context.contentResolver, uri)
            ImageDecoder.decodeBitmap(source) { decoder, _, _ ->
                decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
                decoder.setTargetSampleSize(2) // Reduce memory usage
            }
        }
    } catch (e: Exception) {
        e.printStackTrace()
        Log.e("CameraError", "Failed to load bitmap: ${e.message}")
        null
    }
}


