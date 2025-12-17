package com.example.kotlinarchiecture.ui.components

import android.content.Context
import android.media.MediaPlayer

/**
 * Manager de son optimisé.
 * Évite de recréer un objet à chaque clic pour économiser la mémoire.
 */
class SoundManager(private val context: Context) {
    private var mediaPlayer: MediaPlayer? = null
    private var currentResId: Int? = null

    fun playSound(soundResId: Int) {
        try {
            // Si c'est le même son, on le remet juste à zéro
            if (mediaPlayer != null && currentResId == soundResId) {
                mediaPlayer?.seekTo(0) // On revient au début
                mediaPlayer?.start()
                return
            }

            // Si c'est un nouveau son, on nettoie l'ancien
            mediaPlayer?.release()

            // On crée le nouveau lecteur
            mediaPlayer = MediaPlayer.create(context, soundResId)
            currentResId = soundResId

            mediaPlayer?.start()

            // On libère la mémoire quand le son est fini
            mediaPlayer?.setOnCompletionListener {
                // Optionnel : on ne release pas ici pour pouvoir le rejouer plus vite au prochain clic
                // On peut juste le garder en pause au début
            }
        } catch (e: Exception) {
            e.printStackTrace() // Évite de faire crash l'app si le fichier son est corrompu
        }
    }

    /**
     * À appeler quand on n'a plus besoin du manager (ex: fermeture de l'app)
     */
    fun release() {
        mediaPlayer?.release()
        mediaPlayer = null
    }
}