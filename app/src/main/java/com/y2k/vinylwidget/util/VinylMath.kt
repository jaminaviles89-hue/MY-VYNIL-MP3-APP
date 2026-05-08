package com.y2k.vinylwidget.util

import kotlin.math.abs

object VinylMath {
    private const val RPM_PLAYING = 33f
    private const val DEGREES_PER_ROTATION = 360f

    fun angleForElapsed(elapsedMs: Long): Float {
        val rotationsPerMs = RPM_PLAYING / 60_000f
        return (elapsedMs * rotationsPerMs * DEGREES_PER_ROTATION) % DEGREES_PER_ROTATION
    }

    fun rewindVelocity(deltaPx: Float, deltaTimeMs: Long): Float {
        if (deltaTimeMs <= 0) return 0f
        val pxPerMs = deltaPx / deltaTimeMs
        return -abs(pxPerMs) * 14f
    }
}
