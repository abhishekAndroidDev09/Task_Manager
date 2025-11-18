package com.myapplication.utlis

import android.app.Activity
import android.content.Context
import androidx.core.view.WindowInsetsControllerCompat



    fun setStatusBarColor(color: Int, isLight: Boolean = false, context: Activity) {

        // Change status bar background color (works on all versions)
        context.window.statusBarColor = color // still works, safe to use

        // Control icon color (light/dark)
        val controller = WindowInsetsControllerCompat(context.window, context.window.decorView)
        controller.isAppearanceLightStatusBars = isLight
    }
