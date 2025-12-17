package com.example.kotlinarchiecture.ui.components

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager

//!Trouver sur internet!
fun vibrerTelephone(context: Context, duree: Long = 100) {
    // On récupère le service de vibration selon la version d'Android
    val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
        vibratorManager.defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    }

    // On lance la vibration
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        // Pour les Android récents (Oreo et +)
        vibrator.vibrate(VibrationEffect.createOneShot(duree, VibrationEffect.DEFAULT_AMPLITUDE))
    } else {
        // Pour les vieux téléphones
        @Suppress("DEPRECATION")
        vibrator.vibrate(duree)
    }
}