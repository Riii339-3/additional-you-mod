package io.github.riiimc.additional_you.events

import io.github.riiimc.additional_you.data.NickManager
import io.github.riiimc.additional_you.data.PlayerFpsData
import net.minecraft.network.chat.Component
import net.minecraftforge.event.entity.player.PlayerEvent
import net.minecraftforge.eventbus.api.SubscribeEvent

class PlayerEvents {
    @SubscribeEvent
    fun onNameFormat(event: PlayerEvent.NameFormat) {

        NickManager.nicknames[event.entity.uuid]?.let {
            event.displayname = it
        }

        if (event.entity.persistentData.getBoolean("showFps")) {
            event.displayname = Component.literal(event.entity.gameProfile.name + " [FPS: ${PlayerFpsData.get(event.entity.uuid)}]")
        }
    }
}