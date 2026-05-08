# Android Y2K Vinyl Widget (Kotlin)

## ¿Dónde lo puedo visualizar o probar?

### Opción A: En Android Studio (recomendado)

1. Abre la carpeta del proyecto en Android Studio.
2. Sincroniza Gradle y ejecuta en un emulador con Android 8.0+.
3. Abre la app **Y2K Vinyl Widget**.
4. Pulsa **"Habilitar acceso a notificaciones"**.
5. Vuelve al launcher del emulador.
6. Mantén pulsado la pantalla de inicio → **Widgets** → agrega **Y2K Vinyl Widget (4x2)**.

### Opción B: En dispositivo físico

1. Compila APK debug (`assembleDebug`).
2. Instala el APK en tu teléfono.
3. Repite los mismos pasos de permisos + añadir widget en home.

---

## Estructura del proyecto

- `app/src/main/AndroidManifest.xml`: Receiver del widget + `NotificationListenerService` + actividad de personalización.
- `app/src/main/java/com/y2k/vinylwidget/widget`: `GlanceAppWidget` y `GlanceAppWidgetReceiver`.
- `app/src/main/java/com/y2k/vinylwidget/media`: Estado de reproducción y servicio para metadata en tiempo real.
- `app/src/main/java/com/y2k/vinylwidget/util/VinylMath.kt`: fórmula de rotación 33 RPM y velocidad de rebobinado.
- `app/src/main/res/layout/widget_vinyl_remoteviews.xml`: capas visuales (chasis > vinilo > carátula > brazo).

## Fórmulas clave

### Rotación del vinilo (33 RPM)

- RPM objetivo = `33`
- Rotaciones por milisegundo = `33 / 60000`
- Ángulo actual:

`angle = (elapsedMs * (33 / 60000) * 360) % 360`

Implementado en `VinylMath.angleForElapsed`.

### Rebobinado por gesto

- Se calcula velocidad horizontal del gesto:

`pxPerMs = deltaPx / deltaTimeMs`

- Se aplica inversión para efecto rewind:

`rewindVelocity = -abs(pxPerMs) * 14`

Implementado en `VinylMath.rewindVelocity`.

## Integración MediaSession (siguiente paso)

1. En `PlayerNotificationListenerService.onNotificationPosted` parsear `Notification.MediaStyle`.
2. Leer `EXTRA_TITLE`, `EXTRA_TEXT`, `largeIcon`.
3. Actualizar `PlaybackRepository`.
4. Llamar `VinylWidget().update(context, glanceId)` para refrescar.
5. Para play/pause/next/prev, usar `MediaSessionManager.getActiveSessions(...)` y `MediaController.TransportControls`.

## Publicación Play Store / APK

- APK debug: `./gradlew assembleDebug`
- AAB release: `./gradlew bundleRelease`
- Activar firma de release en `build.gradle.kts` con `signingConfigs`.
- Cumplir política de permiso de notificaciones explicando uso en onboarding.
