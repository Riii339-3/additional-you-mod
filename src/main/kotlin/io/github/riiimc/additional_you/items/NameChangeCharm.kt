package io.github.riiimc.additional_you.items

import io.github.riiimc.additional_you.data.NickManager
import net.minecraft.nbt.CompoundTag
import net.minecraft.world.entity.player.Player
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraftforge.common.capabilities.ICapabilityProvider
import net.minecraftforge.common.extensions.IForgeItem
import top.theillusivec4.curios.api.CuriosApi
import top.theillusivec4.curios.api.SlotContext
import top.theillusivec4.curios.api.type.capability.ICurio
import top.theillusivec4.curios.api.type.capability.ICurioItem


class NameChangeCharm(properties: Properties): Item(properties), ICurioItem {
    override fun initCapabilities(stack: ItemStack, nbt: CompoundTag?): ICapabilityProvider {
        return CuriosApi.createCurioProvider(object : ICurio {
            override fun getStack(): ItemStack {
                return stack
            }

            override fun onEquip(slotContext: SlotContext, prevStack: ItemStack) {
                val player = slotContext.entity as Player
                NickManager.nicknames[player.uuid] = stack.hoverName
                player.refreshDisplayName()
            }

            override fun onUnequip(slotContext: SlotContext, newStack: ItemStack) {
                val player = slotContext.entity as Player
                player.name
                NickManager.nicknames.remove(player.uuid)
                player.refreshDisplayName()
            }
        })
    }

}