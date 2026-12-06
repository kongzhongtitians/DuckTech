package gd.rf.kongzhongtitian.DuckTech.keys;

import com.mojang.blaze3d.platform.InputConstants;
import gd.rf.kongzhongtitian.DuckTech.DuckTech;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.essence_weather_instrument.EssenceWeatherMachineButtonPacketRegister;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = DuckTech.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DTKeyMappings {
    public static final String CATEGORY = DuckTech.MODID;
    public static final KeyMapping ARMOR_SKILL_1 = new KeyMapping(
            "gui.ducktech.armor_skill_1",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F,
            CATEGORY
    );
    public static final KeyMapping ARMOR_SKILL_2 = new KeyMapping(
            "gui.ducktech.armor_skill_2",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F,
            CATEGORY
    );
    public static final KeyMapping ARMOR_SKILL_3 = new KeyMapping(
            "gui.ducktech.armor_skill_3",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F,
            CATEGORY
    );

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(ARMOR_SKILL_1);
        event.register(ARMOR_SKILL_2);
        event.register(ARMOR_SKILL_3);
    }

    public static void loadKey(){
        while (DTKeyMappings.ARMOR_SKILL_1.consumeClick()) {
            EssenceWeatherMachineButtonPacketRegister.CHANNEL.sendToServer(new TogglePacket());
        }
        while (DTKeyMappings.ARMOR_SKILL_2.consumeClick()) {
            EssenceWeatherMachineButtonPacketRegister.CHANNEL.sendToServer(new TogglePacket());
        }
        while (DTKeyMappings.ARMOR_SKILL_3.consumeClick()) {
            EssenceWeatherMachineButtonPacketRegister.CHANNEL.sendToServer(new TogglePacket());
        }
    }
}
