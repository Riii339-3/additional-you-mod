package io.github.riiimc.additional_you.client.network

import net.minecraft.resources.ResourceLocation
import net.minecraftforge.network.NetworkRegistry
import net.minecraftforge.network.simple.SimpleChannel

object NetworkHandler {
    private const val PROTOCOL = "1"

    val CHANNEL: SimpleChannel =
        NetworkRegistry.newSimpleChannel(
            ResourceLocation("yourmod", "main"),
            { PROTOCOL },
            PROTOCOL::equals,
            PROTOCOL::equals
        )

    fun register() {
        var id = 0

        CHANNEL.registerMessage(
            id++,
            FpsPacket::class.java,
            FpsPacket.Companion::encode,
            FpsPacket.Companion::decode,
            FpsPacket.Companion::handle
        )
    }
}