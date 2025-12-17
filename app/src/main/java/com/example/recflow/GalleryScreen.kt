package com.example.recflow

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import android.graphics.ImageDecoder
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.border
import android.provider.MediaStore

@Composable
fun GalleryScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val flowerClassifier = remember { FlowerClassifier(context) }

    val imageUri = remember { mutableStateOf<Uri?>(null) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) {
        imageUri.value = it
    }

    val flowerResult = remember { mutableStateOf("") }
    val flowerDetails = remember { mutableStateOf<FlowerInfo?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 🔙 Back Button
        Button(
            onClick = onBack,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(bottom = 8.dp)
        ) {
            Text("🔙 Back")
        }

        Button(
            onClick = { launcher.launch("image/*") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("📁 Pick from Gallery")
        }

        imageUri.value?.let { uri ->
            Spacer(modifier = Modifier.height(16.dp))

            Image(
                painter = rememberAsyncImagePainter(model = uri),
                contentDescription = null,
                modifier = Modifier
                    .size(250.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .border(2.dp, Color.Gray, RoundedCornerShape(12.dp))
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    @Suppress("DEPRECATION")
                    val bitmap = MediaStore.Images.Media.getBitmap(context.contentResolver, uri)

                    // Get detailed flower information
                    val detailedInfo = flowerClassifier.classifyWithDetails(bitmap)
                    flowerDetails.value = detailedInfo

                    if (detailedInfo != null) {
                        flowerResult.value = detailedInfo.commonName
                    } else {
                        // Fallback to basic classification
                        flowerResult.value = flowerClassifier.classify(bitmap)
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("🌼 Get Flower Details")
            }

            if (flowerResult.value.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))

                // Show flower name
                Text(
                    text = "Detected Flower: 🌸 ${flowerResult.value}",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF006400)
                )

                // Show detailed information if available
                flowerDetails.value?.let { info ->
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
