package io.github.riiimc.additional_you.items

import io.github.riiimc.additional_you.data.NickManager
import io.github.riiimc.additional_you.data.PlayerFpsData
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.TooltipFlag
import net.minecraft.world.level.Level
import net.minecraftforge.common.capabilities.ICapabilityProvider
import top.theillusivec4.curios.api.CuriosApi
import top.theillusivec4.curios.api.SlotContext
import top.theillusivec4.curios.api.type.capability.ICurio
import top.theillusivec4.curios.api.type.capability.ICurioItem
import kotlin.collections.set

class PlayerFPSReader(properties: Properties): Item(properties), ICurioItem {
    override fun initCapabilities(stack: ItemStack, nbt: CompoundTag?): ICapabilityProvider {
        return CuriosApi.createCurioProvider(object : ICurio {
            override fun getStack(): ItemStack {
                return stack
            }
            override fun onEquip(slotContext: SlotContext, prevStack: ItemStack) {
                val player = slotContext.entity as Player
                player.persistentData.putBoolean("showFps", true)
                player.refreshDisplayName()
            }

            override fun onUnequip(slotContext: SlotContext, newStack: ItemStack) {
                val player = slotContext.entity as Player
                player.name
                player.persistentData.putBoolean("showFps", false)
                player.refreshDisplayName()
            }

            override fun curioTick(slotContext: SlotContext) {
                 var lastSendTime = 0L
                 val now = System.currentTimeMillis()

                    if (now - lastSendTime >= 1000) {
                        lastSendTime = now

                        val player = slotContext.entity as Player
                        val fps = PlayerFpsData.get(player.uuid)
                        player.persistentData.putInt("fps", fps)
                        player.refreshDisplayName()
                    }
            }
        })
    }
}