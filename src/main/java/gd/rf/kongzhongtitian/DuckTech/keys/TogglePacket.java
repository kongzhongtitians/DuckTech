package gd.rf.kongzhongtitian.DuckTech.keys;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/**
 * 盔甲技能开关包。包体只携带技能编号，服务端据此翻转对应技能的开关状态。
 * 三个技能目前都来自冷冻精华盔甲套装：
 * 0 = 冰霜行者，1 = 水下呼吸，2 = 水下速掘。
 */
public class TogglePacket {

    public static final int SKILL_FROST_WALKER = 0;
    public static final int SKILL_WATER_BREATHING = 1;
    public static final int SKILL_HASTE = 2;

    /** 每个技能在玩家持久化数据中的开关标签。 */
    private static final String[] ENABLED_TAGS = new String[]{
            "armor_skill_1",
            "armor_skill_2",
            "armor_skill_3"
    };

    /** 每个技能对应的翻译键（用于动作条提示）。 */
    private static final String[] NAME_KEYS = new String[]{
            "gui.ducktech.armor_skill_1",
            "gui.ducktech.armor_skill_2",
            "gui.ducktech.armor_skill_3"
    };

    /** 兼容旧引用：第一个技能（冰霜行者）的标签。 */
    public static final String ENABLED_TAG = ENABLED_TAGS[SKILL_FROST_WALKER];

    private final int skill;

    public TogglePacket(int skill) {
        this.skill = clamp(skill);
    }

    public TogglePacket(FriendlyByteBuf buf) {
        // 夹取范围，防止异常包导致数组越界
        this.skill = clamp(buf.readVarInt());
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeVarInt(skill);
    }

    public static void handle(TogglePacket msg, Supplier<NetworkEvent.Context> supplier) {
        NetworkEvent.Context ctx = supplier.get();
        ctx.enqueueWork(() -> {
            ServerPlayer player = ctx.getSender();
            if (player == null) {
                return;
            }

            boolean next = !isEnabled(player, msg.skill);
            player.getPersistentData().putBoolean(ENABLED_TAGS[msg.skill], next);

            player.displayClientMessage(Component.translatable("gui.ducktech.state",
                    Component.translatable(NAME_KEYS[msg.skill]),
                    Component.translatable(next ? "gui.ducktech.on" : "gui.ducktech.off")), true);
        });
        ctx.setPacketHandled(true);
    }

    /** 查询某个技能是否开启，未设置过时默认开启。 */
    public static boolean isEnabled(Player player, int skill) {
        CompoundTag tag = player.getPersistentData();
        String key = ENABLED_TAGS[clamp(skill)];
        return !tag.contains(key) || tag.getBoolean(key);
    }

    private static int clamp(int skill) {
        return Math.max(0, Math.min(ENABLED_TAGS.length - 1, skill));
    }
}