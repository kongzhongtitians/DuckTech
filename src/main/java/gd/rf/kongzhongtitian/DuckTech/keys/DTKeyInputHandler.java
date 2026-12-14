package gd.rf.kongzhongtitian.DuckTech.keys;

import gd.rf.kongzhongtitian.DuckTech.DuckTech;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

        /**
  * 客户端 tick 轮询按键。
  * ClientTickEvent 属于 Forge（游戏）事件总线，必须用 Bus.FORGE 注册；
  * 写在 @Mod 主类里而不显式注册的 @SubscribeEvent 不会被触发。
  */
        @Mod.EventBusSubscriber(
                modid = DuckTech.MODID,
                value = Dist.CLIENT,
                bus = Mod.EventBusSubscriber.Bus.FORGE
        )
public class DTKeyInputHandler {

            @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
                if (event.phase != TickEvent.Phase.END) {
                        return;
                    }
                DTKeyMappings.loadKey();
            }
}