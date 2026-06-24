package io.github.riiimc.additional_you.client.network

import io.github.riiimc.additional_you.data.PlayerFpsData
import net.minecraft.network.FriendlyByteBuf
import net.minecraftforge.network.NetworkEvent
import java.util.function.Supplier

class FpsPacket(
    val fps: Int
) {
    companion object {
        fun encode(msg: FpsPacket, buf: FriendlyByteBuf) {
            buf.writeInt(msg.fps)
        }

        fun decode(buf: FriendlyByteBuf): FpsPacket {
            return FpsPacket(buf.readInt())
        }

        fun handle(msg: FpsPacket, ctx: Supplier<NetworkEvent.Context>) {
            ctx.get().enqueueWork {
                val player = ctx.get().sender ?: return@enqueueWork

                PlayerFpsData.set(player.uuid, msg.fps)
            }
            ctx.get().packetHandled = true
        }
    }
}