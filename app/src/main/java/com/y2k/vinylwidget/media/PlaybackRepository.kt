package com.y2k.vinylwidget.media

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object PlaybackRepository {
    private val _state = MutableStateFlow(NowPlayingState())
    val state: StateFlow<NowPlayingState> = _state

    fun update(newState: NowPlayingState) {
        _state.value = newState
    }
}
