// FlowerClassifier.kt
package com.example.recflow

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.channels.FileChannel
import android.provider.MediaStore

class FlowerClassifier(context: Context) {
    private var interpreter: Interpreter

    init {
        val assetFileDescriptor = context.assets.openFd("flower_model.tflite")
        val fileInputStream = FileInputStream(assetFileDescriptor.fileDescriptor)
        val fileChannel = fileInputStream.channel
        val startOffset = assetFileDescriptor.startOffset
        val declaredLength = assetFileDescriptor.declaredLength
        val modelByteBuffer = fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength)
        interpreter = Interpreter(modelByteBuffer)
    }


    fun classify(bitmap: Bitmap): String {
        val resized = Bitmap.createScaledBitmap(bitmap, 224, 224, true)
        val inputBuffer = ByteBuffer.allocateDirect(4 * 224 * 224 * 3)
        inputBuffer.order(ByteOrder.nativeOrder())
        for (y in 0 until 224) {
            for (x in 0 until 224) {
                val pixel = resized.getPixel(x, y)
                inputBuffer.putFloat(((pixel shr 16 and 0xFF) / 255.0f))
                inputBuffer.putFloat(((pixel shr 8 and 0xFF) / 255.0f))
                inputBuffer.putFloat(((pixel and 0xFF) / 255.0f))
            }
        }


        val output = Array(1) { FloatArray(102) }
        interpreter.run(inputBuffer, output)

        val labelIndex = output[0].indices.maxByOrNull { output[0][it] } ?: -1
        return FlowerLabels.labels.getOrElse(labelIndex) { "Unknown" }
    }
    // Add this method to your existing FlowerClassifier.kt
    fun classifyWithDetails(bitmap: Bitmap): FlowerInfo? {
        val flowerName = classify(bitmap)
        return FlowerDatabase.getFlowerInfo(flowerName)
    }


    companion object {
        fun getBitmapFromUri(context: Context, uri: Uri): Bitmap {
            return if (Build.VERSION.SDK_INT < 28) {
                MediaStore.Images.Media.getBitmap(context.contentResolver, uri)
            } else {
                val source = ImageDecoder.createSource(context.contentResolver, uri)
                ImageDecoder.decodeBitmap(source)
            }
        }
    }
}
