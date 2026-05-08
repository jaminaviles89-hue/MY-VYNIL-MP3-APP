package com.y2k.vinylwidget.media

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class PlayerNotificationListenerService : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        // TODO: parse MediaStyle notifications for Spotify, YT Music, local players.
        // Read extras: EXTRA_TITLE, EXTRA_TEXT, and largeIcon for album art.
        // Update PlaybackRepository and request widget refresh.
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification) = Unit

    fun sendTransportCommand(command: String) {
        // TODO: route to MediaSessionManager active sessions and send callbacks.
        // play/pause -> KeyEvent KEYCODE_MEDIA_PLAY_PAUSE
        // next -> KEYCODE_MEDIA_NEXT
        // previous/rewind -> KEYCODE_MEDIA_PREVIOUS
    }
}
