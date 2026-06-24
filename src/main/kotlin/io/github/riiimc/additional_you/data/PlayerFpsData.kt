package io.github.riiimc.additional_you.data

import java.util.UUID

object PlayerFpsData {
    private val fpsMap = mutableMapOf<UUID, Int>()

    fun set(uuid: UUID, fps: Int) {
        fpsMap[uuid] = fps
    }

    fun get(uuid: UUID): Int {
        return fpsMap[uuid] ?: 0
    }
}