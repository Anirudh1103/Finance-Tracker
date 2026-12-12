package com.financetracker.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application entry point enabling Hilt dependency injection across the app.
 */
@HiltAndroidApp
class FinanceTrackerApplication : Application()
