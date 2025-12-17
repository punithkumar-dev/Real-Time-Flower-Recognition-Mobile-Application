package com.example.recflow

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CameraGalleryScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("📸 Camera/Gallery Screen")
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = {
            // TODO: Add camera/gallery logic here
        }) {
            Text("Open Image Picker")
        }
    }
}
