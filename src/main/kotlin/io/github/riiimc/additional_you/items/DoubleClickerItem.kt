package io.github.riiimc.additional_you.items

import net.minecraft.world.InteractionResult
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.context.UseOnContext

class DoubleClickerItem(properties: Properties): Item(properties) {
    override fun onItemUseFirst(stack: ItemStack, context: UseOnContext): InteractionResult? {
        val player = context.player ?: return super.onItemUseFirst(stack, context)
        val offhandItem = player.offhandItem
        offhandItem.use(player.level(), player, context.hand)
        offhandItem.use(player.level(), player, context.hand)
        return super.onItemUseFirst(stack, context)
    }
}