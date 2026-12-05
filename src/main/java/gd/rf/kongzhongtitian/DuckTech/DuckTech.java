package gd.rf.kongzhongtitian.DuckTech;

import gd.rf.kongzhongtitian.DuckTech.blocks.gui.DTMenu;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.essence_weather_instrument.EssenceWeatherMachineButtonPacketRegister;
import gd.rf.kongzhongtitian.DuckTech.blocks.reg.DTBlockEntity;
import gd.rf.kongzhongtitian.DuckTech.blocks.reg.DTBlocks;
import gd.rf.kongzhongtitian.DuckTech.config.DTConfig;
import gd.rf.kongzhongtitian.DuckTech.enchantments.DTEnchantments;
import gd.rf.kongzhongtitian.DuckTech.entities.DTEntities;
import gd.rf.kongzhongtitian.DuckTech.items.DTCreativeTab;
import gd.rf.kongzhongtitian.DuckTech.items.DTItems;
import gd.rf.kongzhongtitian.DuckTech.keys.FrozenEssenceFrostWalkerTogglePacket;
import gd.rf.kongzhongtitian.DuckTech.keys.FrozenEssenceKeyMappings;
import gd.rf.kongzhongtitian.DuckTech.recipe.DTRecipe;
import gd.rf.kongzhongtitian.DuckTech.recipe.DTRecipeSerializers;
import gd.rf.kongzhongtitian.DuckTech.sounds.DTSounds;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLConstructModEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLLoader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(DuckTech.MOD_ID)
public class DuckTech {
    public static final String MODID = "ducktech";
    public static final String MOD_ID = MODID;

    public static final Logger LOGGER = LogManager.getLogger();

    public DuckTech(FMLJavaModLoadingContext context)
    {
        DTConfig.register();
        IEventBus modEventBus = context.getModEventBus();
        modEventBus.addListener(this::onConstructMod);

        if(FMLLoader.getDist().isClient()){
            modEventBus.addListener(DTClientEvents::onClientSetup);
        }

        LOGGER.info("|----l  |    |  /----  |  / --------- |----  /----  |");
        LOGGER.info("|     | |    | |     l | /      |     |     |     l |");
        LOGGER.info("|     | |    | |       |/       |     |     |       |");
        LOGGER.info("|     | |    | |       |        |     |---- |       |----、");
        LOGGER.info("|     | |    | |       |l       |     |     |       |    |");
        LOGGER.info("|     | |    | |     / | l      |     |     |     / |    |");
        LOGGER.info("|----/  l----|  l----  |  l     |     |----  l----  |    |");
        LOGGER.info("DuckTech Version:Internal Testing");

        DTCreativeTab.CREATIVE_TABS.register(modEventBus);
        DTSounds.SOUND_EVENTS.register(modEventBus);
        DTBlocks.BLOCKS.register(modEventBus);
        DTEntities.ENTITY_TYPES.register(modEventBus);
        DTItems.ITEMS.register(modEventBus);
        DTBlockEntity.BLOCK_ENTITY_TYPES.register(modEventBus);
        DTRecipe.RECIPE_TYPES.register(modEventBus);
        DTRecipeSerializers.SERIALIZERS.register(modEventBus);
        DTMenu.MENUS.register(modEventBus);
        DTEnchantments.ENCHANTMENTS.register(modEventBus);
        LOGGER.info("DuckTech Has Loaded");
    }
    private void onConstructMod(final FMLConstructModEvent event) {
        // 在这里处理 FMLConstructModEvent
    }

    @OnlyIn(Dist.CLIENT)
    public static class DTClientEvents{
        @OnlyIn(Dist.CLIENT)
        public static void onClientSetup(FMLClientSetupEvent event){
            if(DTBlocks.MEOW_MACHINE!=null){
                ItemBlockRenderTypes.setRenderLayer(DTBlocks.MEOW_MACHINE.get(), RenderType.cutout());
                LOGGER.info("DuckTech Client Setup.");
            }
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        while (FrozenEssenceKeyMappings.TOGGLE_FROST_WALKER.consumeClick()) {
            EssenceWeatherMachineButtonPacketRegister.CHANNEL.sendToServer(new FrozenEssenceFrostWalkerTogglePacket());
        }
    }
}
