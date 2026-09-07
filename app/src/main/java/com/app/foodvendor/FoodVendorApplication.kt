package com.app.foodvendor

// Imports android's application class
import android.app.Application
// Imports Hilt's application annotation
import dagger.hilt.android.HiltAndroidApp

// Tells Hilt to generate the application-level dependency container
@HiltAndroidApp
class FoodVendorApplication : Application()