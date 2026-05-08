package com.y2k.vinylwidget.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import com.y2k.vinylwidget.R

class VinylWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent { VinylWidgetContent() }
    }
}

@Composable
private fun VinylWidgetContent() {
    Column(modifier = GlanceModifier.fillMaxSize()) {
        Image(provider = ImageProvider(R.drawable.widget_vinyl_chassis), contentDescription = "Vinyl Deck")
    }
}
