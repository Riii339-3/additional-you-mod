package io.github.riiimc.additional_you

import com.mojang.logging.LogUtils
import io.github.riiimc.additional_you.client.network.FpsPacket
import io.github.riiimc.additional_you.client.network.NetworkHandler
import io.github.riiimc.additional_you.events.PlayerEvents
import io.github.riiimc.additional_you.registries.YouModRegistries
import net.minecraft.client.Minecraft
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Blocks
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.common.MinecraftForge
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent
import net.minecraftforge.event.TickEvent
import net.minecraftforge.event.server.ServerStartingEvent
import net.minecraftforge.eventbus.api.SubscribeEvent
import net.minecraftforge.fml.ModLoadingContext
import net.minecraftforge.fml.common.Mod
import net.minecraftforge.fml.common.Mod.EventBusSubscriber
import net.minecraftforge.fml.config.ModConfig
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext
import net.minecraftforge.registries.ForgeRegistries
import org.slf4j.Logger
import java.util.function.Consumer

// The value here should match an entry in the META-INF/mods.toml file
@Mod(AdditionalYou.Companion.MODID)
class AdditionalYou {
    init {
        val modEventBus = FMLJavaModLoadingContext.get().modEventBus

        // Register the commonSetup method for modloading

        YouModRegistries.ITEMS.register(modEventBus)
        YouModRegistries.BLOCKS.register(modEventBus)
        YouModRegistries.BLOCK_ENTITY_TYPES.register(modEventBus)

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this)
        MinecraftForge.EVENT_BUS.register(PlayerEvents())

        NetworkHandler.register()

        // Register the item to a creative tab
        modEventBus.addListener<BuildCreativeModeTabContentsEvent?>(Consumer { event: BuildCreativeModeTabContentsEvent? ->
            this.addCreative(
                event!!
            )
        })

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC)
    }

    private fun commonSetup(event: FMLCommonSetupEvent?) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP")
        LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT))

        if (Config.logDirtBlock) LOGGER.info("DIRT BLOCK >> {}", ForgeRegistries.BLOCKS.getKey(Blocks.DIRT))

        LOGGER.info(Config.magicNumberIntroduction + Config.magicNumber)

        Config.items!!.forEach(Consumer { item: Item? -> LOGGER.info("ITEM >> {}", item.toString()) })
    }

    // Add the example block item to the building blocks tab
    private fun addCreative(event: BuildCreativeModeTabContentsEvent) {
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    fun onServerStarting(event: ServerStartingEvent?) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting")
    }
    private var lastSendTime = 0L

    @SubscribeEvent
    fun clientTick(event: TickEvent.ClientTickEvent) {
        val now = System.currentTimeMillis()

        if (now - lastSendTime >= 1000) {
            lastSendTime = now
            val mc = Minecraft.getInstance()

            if (mc.player == null) return
            if (mc.connection == null) return

            NetworkHandler.CHANNEL.sendToServer(
                FpsPacket(mc.fps)
            )
        }
    }


    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @EventBusSubscriber(modid = MODID, bus = EventBusSubscriber.Bus.MOD, value = [Dist.CLIENT])
    object ClientModEvents {
        @SubscribeEvent
        fun onClientSetup(event: FMLClientSetupEvent?) {
            // Some client setup code
            LOGGER.info("HELLO FROM CLIENT SETUP")
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().user.getName())
        }
    }

    companion object {
        // Define mod id in a common place for everything to reference
        const val MODID: String = "additional_you"

        // Directly reference a slf4j logger
        private val LOGGER: Logger = LogUtils.getLogger()



    }
}
