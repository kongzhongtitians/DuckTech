package gd.rf.kongzhongtitian.DuckTech.keys;

import com.mojang.blaze3d.platform.InputConstants;
import gd.rf.kongzhongtitian.DuckTech.DuckTech;
import gd.rf.kongzhongtitian.DuckTech.api.ButtonPacketRegister;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DuckTech.MODID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DTKeyMappings {
    public static final String CATEGORY = DuckTech.MODID;
    public static final KeyMapping ARMOR_SKILL_1 = new KeyMapping(
            "gui.ducktech.armor_skill_1",
            KeyConflictContext.IN_GAME,
            InputConstants.UNKNOWN,
            CATEGORY
    );
    public static final KeyMapping ARMOR_SKILL_2 = new KeyMapping(
            "gui.ducktech.armor_skill_2",
            KeyConflictContext.IN_GAME,
            InputConstants.UNKNOWN,
            CATEGORY
    );
    public static final KeyMapping ARMOR_SKILL_3 = new KeyMapping(
            "gui.ducktech.armor_skill_3",
            KeyConflictContext.IN_GAME,
            InputConstants.UNKNOWN,
            CATEGORY
    );

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(ARMOR_SKILL_1);
        event.register(ARMOR_SKILL_2);
        event.register(ARMOR_SKILL_3);
    }

    public static void loadKey(){
        // 技能 1 = 冰霜行者
        while (DTKeyMappings.ARMOR_SKILL_1.consumeClick()) {
            ButtonPacketRegister.CHANNEL.sendToServer(new TogglePacket(TogglePacket.SKILL_FROST_WALKER));
        }
        // 技能 2 = 水下呼吸
        while (DTKeyMappings.ARMOR_SKILL_2.consumeClick()) {
            ButtonPacketRegister.CHANNEL.sendToServer(new TogglePacket(TogglePacket.SKILL_WATER_BREATHING));
        }
        // 技能 3 = 水下速掘
        while (DTKeyMappings.ARMOR_SKILL_3.consumeClick()) {
            ButtonPacketRegister.CHANNEL.sendToServer(new TogglePacket(TogglePacket.SKILL_HASTE));
        }
    }
}
