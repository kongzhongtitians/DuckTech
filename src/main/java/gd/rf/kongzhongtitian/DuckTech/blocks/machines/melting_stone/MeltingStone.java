package gd.rf.kongzhongtitian.DuckTech.blocks.machines.melting_stone;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/**
 * 熔石：外观与普通石头一致，被放下（或被放置到世界中）2 秒后自行变成熔岩源方块。
 *
 * 实现方式是原版 scheduled tick（安排刻）：
 * - onPlace 时向该位置安排 40 tick（2 秒）后的 tick；
 * - 到点时检查该位置当前仍是熔石，才替换成熔岩，避免玩家在 2 秒内把方块换掉后误伤新方块。
 * 安排刻会随区块存档持久化，所以中途退出游戏再进，倒计时仍然有效。
 */
public class MeltingStone extends Block {

    /** 融化为熔岩前的延迟（tick）：40 tick = 2 秒。 */
    public static final int MELT_DELAY_TICKS = 40;

    public MeltingStone(Properties properties) {
        super(properties);
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        super.onPlace(state, level, pos, oldState, isMoving);
        // 仅在服务端安排刻，客户端不需要也不允许调度
        if (!level.isClientSide) {
            level.scheduleTick(pos, this, MELT_DELAY_TICKS);
        }
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        // 再次确认该位置确实还是熔石（可能已被破坏或被其他方块替换）
        if (level.getBlockState(pos).is(this)) {
            level.setBlockAndUpdate(pos, Blocks.LAVA.defaultBlockState());
        }
    }
}
