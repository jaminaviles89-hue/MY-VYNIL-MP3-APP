package com.y2k.vinylwidget.widget

import androidx.glance.appwidget.GlanceAppWidgetReceiver

class VinylWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget = VinylWidget()
}
