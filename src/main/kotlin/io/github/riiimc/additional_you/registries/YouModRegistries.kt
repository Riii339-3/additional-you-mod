package io.github.riiimc.additional_you.registries

import io.github.riiimc.additional_you.AdditionalYou
import io.github.riiimc.additional_you.items.NameChangeCharm
import io.github.riiimc.additional_you.items.PlayerFPSReader
import io.github.riiimc.additional_you.items.TouhuDeathItem
import net.minecraft.world.item.Item
import net.minecraft.world.item.Rarity
import net.minecraftforge.registries.DeferredRegister
import net.minecraftforge.registries.ForgeRegistries
import java.util.function.Supplier


object YouModRegistries {

    val ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, AdditionalYou.MODID)
    val BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, AdditionalYou.MODID)
    val BLOCK_ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, AdditionalYou.MODID)

    val NAME_CHANGE_CHARM = ITEMS.register("name_change_charm", Supplier { NameChangeCharm(Item.Properties().stacksTo(1))})

    val TOUHU_DEATH_ITEM = ITEMS.register("touhu_death_item", Supplier { TouhuDeathItem(Item.Properties().stacksTo(1).rarity(
        Rarity.EPIC)) })

    //val ATAOKA_SINK = BLOCKS.register("ataoka_sink", Supplier { AtaokaSink(BlockBehaviour.Properties.of()) })
    //val ATAOKA_SINK_ITEM = ITEMS.register("ataoka_sink", Supplier { BlockItem(ATAOKA_SINK.get(), Item.Properties()) })

    //val ATAOCA_SINK = YouModRegistries.BLOCK_ENTITY_TYPES.register("ataoka_sink", Supplier { BlockEntityType.Builder.of( ::AtaokaSinkEntity, YouModRegistries.ATAOKA_SINK.get()).build(null) })

    val FPS_CHARM = ITEMS.register("fps_charm", Supplier {
        PlayerFPSReader(
            Item.Properties().stacksTo(1).rarity(Rarity.RARE)
        )
    })
}