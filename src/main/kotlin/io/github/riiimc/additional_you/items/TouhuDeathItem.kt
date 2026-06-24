package io.github.riiimc.additional_you.items

import io.github.riiimc.additional_you.data.NickManager
import net.minecraft.ChatFormatting
import net.minecraft.core.RegistryAccess
import net.minecraft.core.registries.Registries
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.world.damagesource.DamageSource
import net.minecraft.world.damagesource.DamageSources
import net.minecraft.world.damagesource.DamageType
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
import javax.tools.Tool
import kotlin.collections.set

class TouhuDeathItem(properties: Properties): Item(properties), ICurioItem {
    override fun initCapabilities(stack: ItemStack, nbt: CompoundTag?): ICapabilityProvider {
        return CuriosApi.createCurioProvider(object : ICurio {
            override fun getStack(): ItemStack {
                return stack
            }

            override fun onEquip(slotContext: SlotContext, prevStack: ItemStack) {
                val entity = slotContext.entity
                if (entity.level().isClientSide) return
                entity.kill()
            }
        })
    }

    override fun getName(p_41458_: ItemStack): Component {
        return Component.translatable("item.additional_you.touhu_death_item").withStyle(ChatFormatting.RED)
    }

    override fun appendHoverText(
        stack: ItemStack,
        level: Level?,
        tooltip: MutableList<Component>,
        Flag: TooltipFlag
    ) {
        tooltip.add(
            Component.translatable(
                "item.additional_you.touhu_death_item.tooltip"
            ).withStyle(ChatFormatting.RED)
        )

        super.appendHoverText(stack, level, tooltip, Flag)
    }
}