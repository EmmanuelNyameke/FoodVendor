package com.app.foodvendor.data.storage

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.FileOutputStream

object FoodImageStorage {
    // Copies an image selected from the device into the application's private files directory
    fun copyImageToInternalStorage(context: Context, sourceUri: Uri): String? {
        return try {
            // Create a folder specifically for food images
            val imageDirectory = File(context.filesDir, "food_images")

            // Create the folder if it does not already exist
            if (!imageDirectory.exists()) {
                imageDirectory.mkdirs()
            }

            // Generate a unique file name for the image
            val fileName = "food_${System.currentTimeMillis()}.jpg"

            // Create the destination file
            val destinationFile = File(imageDirectory, fileName)

            // Open the selected image for reading
            val inputStream = context.contentResolver.openInputStream(sourceUri) ?: return null

            // Open the destination file for writing
            val outputStream = FileOutputStream(destinationFile)

            // Copy the image bytes into the application's storage
            inputStream.use { input ->
                outputStream.use { output ->
                    input.copyTo(output)
                }
            }

            // Convert the local file into a URI string
            Uri.fromFile(destinationFile).toString()
        } catch (exception: Exception) {
            // Return null if the image could not be copied
            null
        }
    }
}