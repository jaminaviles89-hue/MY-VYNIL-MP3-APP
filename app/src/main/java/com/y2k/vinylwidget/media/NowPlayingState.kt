package com.y2k.vinylwidget.media

import android.graphics.Bitmap

data class NowPlayingState(
    val title: String = "No track",
    val artist: String = "Waiting for session",
    val albumArt: Bitmap? = null,
    val isPlaying: Boolean = false,
    val positionMs: Long = 0L,
    val durationMs: Long = 1L
)
