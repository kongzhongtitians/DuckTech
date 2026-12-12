package gd.rf.kongzhongtitian.DuckTech.blocks.reg;

import gd.rf.kongzhongtitian.DuckTech.DuckTech;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.advance_shredder.AdvanceShredder;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.air_essence_collector.AirEssenceCollector;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.air_purifier.AirPurifier;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.bedrock_breaker.BedrockBreaker;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.essence_blast_furnace.EssenceBlastFurnace;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.essence_conversion_machine.EssenceConversionMachine;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.essence_earth_furnace.EssenceEarthFurnace;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.essence_furnace.EssenceFurnace;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.essence_weather_instrument.EssenceWeatherInstrument;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.expulsion_machine.ExpulsionMachine;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.fe2thermal_essence_machine.FE2ThermalEssenceMachine;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.frozen_essence_maker.FrozenEssenceMaker;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.injection_machine.InjectionMachine;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.juice_extractor.JuiceExtractor;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.levitation_machine.LevitationMachine;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.meow_machine.*;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.shredder.Shredder;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.thermal_essence_maker.ThermalEssenceMaker;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.void_essence_collector.VoidEssenceCollector;
import gd.rf.kongzhongtitian.DuckTech.blocks.machines.melting_stone.MeltingStone;
import gd.rf.kongzhongtitian.DuckTech.blocks.rubber_sapling.RubberSaplingBlock;
import gd.rf.kongzhongtitian.DuckTech.items.DTItems;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.fml.ModList;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class DTBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, DuckTech.MODID);

    //深板岩矿石
    private static final BlockBehaviour.Properties METAL_DEEPSLATE_ORE_PROPERTIES =
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(4.5F, 3.0F)
                    .requiresCorrectToolForDrops();

    public static final RegistryObject<Block> DEEPSLATE_LEAD_ORE = registerBlock("deepslate_lead_ore",
            () -> new Block(METAL_DEEPSLATE_ORE_PROPERTIES));

    public static final RegistryObject<Block> DEEPSLATE_ALUMINUM_ORE = registerBlock("deepslate_aluminum_ore",
            () -> new Block(METAL_DEEPSLATE_ORE_PROPERTIES));

    public static final RegistryObject<Block> DEEPSLATE_TIN_ORE = registerBlock("deepslate_tin_ore",
            () -> new Block(METAL_DEEPSLATE_ORE_PROPERTIES));

    public static final RegistryObject<Block> DEEPSLATE_SILVER_ORE = registerBlock("deepslate_silver_ore",
            () -> new Block(METAL_DEEPSLATE_ORE_PROPERTIES));


    //材料
    private static final BlockBehaviour.Properties METAL_BLOCK_PROPERTIES =
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(5.0F, 6.0F)
                    .requiresCorrectToolForDrops();

    public static final RegistryObject<Block> LEAD_BLOCK = registerBlock("lead_block",
            () -> new Block(METAL_BLOCK_PROPERTIES));

    public static final RegistryObject<Block> ALUMINUM_BLOCK = registerBlock("aluminum_block",
            () -> new Block(METAL_BLOCK_PROPERTIES));

    public static final RegistryObject<Block> TIN_BLOCK = registerBlock("tin_block",
            () -> new Block(METAL_BLOCK_PROPERTIES));

    public static final RegistryObject<Block> SILVER_BLOCK = registerBlock("silver_block",
            () -> new Block(METAL_BLOCK_PROPERTIES));

    public static final RegistryObject<Block> BRONZE_BLOCK = registerBlock("bronze_block",
            () -> new Block(METAL_BLOCK_PROPERTIES));


    //矿石
    private static final BlockBehaviour.Properties METAL_ORE_PROPERTIES =
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(3.0F, 3.0F)
                    .requiresCorrectToolForDrops();

    public static final RegistryObject<Block> LEAD_ORE = registerBlock("lead_ore",
            () -> new Block(METAL_ORE_PROPERTIES));

    public static final RegistryObject<Block> ALUMINUM_ORE = registerBlock("aluminum_ore",
            () -> new Block(METAL_ORE_PROPERTIES));

    public static final RegistryObject<Block> TIN_ORE = registerBlock("tin_ore",
            () -> new Block(METAL_ORE_PROPERTIES));

    public static final RegistryObject<Block> SILVER_ORE = registerBlock("silver_ore",
            () -> new Block(METAL_ORE_PROPERTIES));


    //raw
    private static final BlockBehaviour.Properties METAL_RAW_BLOCK_PROPERTIES =
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(5.0F, 6.0F)
                    .requiresCorrectToolForDrops();

    public static final RegistryObject<Block> RAW_LEAD_BLOCK = registerBlock("raw_lead_block",
            () -> new Block(METAL_RAW_BLOCK_PROPERTIES));

    public static final RegistryObject<Block> RAW_ALUMINUM_BLOCK = registerBlock("raw_aluminum_block",
            () -> new Block(METAL_RAW_BLOCK_PROPERTIES));

    public static final RegistryObject<Block> RAW_TIN_BLOCK = registerBlock("raw_tin_block",
            () -> new Block(METAL_RAW_BLOCK_PROPERTIES));

    public static final RegistryObject<Block> RAW_SILVER_BLOCK = registerBlock("raw_silver_block",
            () -> new Block(METAL_RAW_BLOCK_PROPERTIES));


    //杂项方块
    private static final BlockBehaviour.Properties METAL_OTHER_BLOCK_PROPERTIES =
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(3.5F, 6.0F);

    // 熔石：属性与普通石头一致（外观也引用原版石头贴图）
    private static final BlockBehaviour.Properties MELTING_STONE_PROPERTIES =
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .sound(SoundType.STONE)
                    .strength(1.5F, 6.0F)
                    .requiresCorrectToolForDrops();

    public static final RegistryObject<Block> MELTING_STONE = registerBlock("melting_stone",
            () -> new MeltingStone(MELTING_STONE_PROPERTIES));

    private static final BlockBehaviour.Properties WOOD_PROPERTIES =
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WOOD)
                    .sound(SoundType.WOOD)
                    .strength(2.0F, 2.0F);

    private static final BlockBehaviour.Properties MACHINE_PROPERTIES =
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(3.5F, 6.0F);

    private static final BlockBehaviour.Properties BEDROCK_BREAKER_PROPERTIES =
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .sound(SoundType.METAL)
                    .strength(10.0F, 1200.0F);

    public static final RegistryObject<Block> MACHINE_CASING = registerBlock("machine_casing",
            () -> new Block(METAL_OTHER_BLOCK_PROPERTIES));
    public static final RegistryObject<Block> BRONZE_MACHINE_CASING = registerBlock("bronze_machine_casing",
            () -> new Block(METAL_OTHER_BLOCK_PROPERTIES));
    public static final RegistryObject<Block> RUBBER_WOOD = registerBlock("rubber_wood",
            () -> new Block(WOOD_PROPERTIES));
    public static final RegistryObject<Block> RUBBER_PLANK = registerBlock("rubber_plank",
            () -> new Block(WOOD_PROPERTIES));
    public static final RegistryObject<Block> RUBBER_LEAVES = registerBlock("rubber_leaves",
    () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES)
        .noOcclusion()
        .isViewBlocking((state, level, pos) -> false)
        .isSuffocating((state, level, pos) -> false)
        .forceSolidOff()
    ));

    public static final RegistryObject<Block> RUBBER_SAPLING = registerBlock("rubber_sapling", RubberSaplingBlock::new);


    //机器
    public static final RegistryObject<Block> SHREDDER = registerBlock("shredder"  ,() -> new Shredder(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> ADVANCE_SHREDDER = registerBlock("advance_shredder"  ,() -> new AdvanceShredder(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> LEVITATION_MACHINE = registerBlock("levitation_machine"  ,() -> new LevitationMachine(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> VOID_ESSENCE_COLLECTOR = registerBlock("void_essence_collector", () -> new VoidEssenceCollector(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> AIR_ESSENCE_COLLECTOR = registerBlock("air_essence_collector", () -> new AirEssenceCollector(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> ESSENCE_FURNACE = registerBlock("essence_furnace", () -> new EssenceFurnace(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> ESSENCE_CONVERSION_MACHINE = registerBlock("essence_conversion_machine", () -> new EssenceConversionMachine(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> INJECTION_MACHINE = registerBlock("injection_machine", () -> new InjectionMachine(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> FE2THERMAL_ESSENCE_MACHINE = registerBlock("fe2thermal_essence_machine", () -> new FE2ThermalEssenceMachine(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> BEDROCK_BREAKER = registerBlock("bedrock_breaker", () -> new BedrockBreaker(BEDROCK_BREAKER_PROPERTIES));

    public static final RegistryObject<Block> THERMAL_ESSENCE_MAKER = registerBlock("thermal_essence_maker", () -> new ThermalEssenceMaker(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> FROZEN_ESSENCE_MAKER = registerBlock("frozen_essence_maker", () -> new FrozenEssenceMaker(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> ESSENCE_EARTH_FURNACE = registerBlock("essence_earth_furnace", () -> new EssenceEarthFurnace(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> JUICE_EXTRACTOR = registerBlock("juice_extractor", () -> new JuiceExtractor(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> ESSENCE_BLAST_FURNACE = registerBlock("essence_blast_furnace", () -> new EssenceBlastFurnace(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> EXPULSION_MACHINE = registerBlock("expulsion_machine", () -> new ExpulsionMachine(MACHINE_PROPERTIES));

    public static final RegistryObject<Block> AIR_PURIFIER = registerBlock("air_purifier", AirPurifier::new);

    public static final RegistryObject<Block> ESSENCE_WEATHER_MACHINE = registerBlock("essence_weather_instrument", EssenceWeatherInstrument::new);

    public static RegistryObject<Block> MEOW_MACHINE = null;

    public static RegistryObject<Block> registerSimpleBlock(String name, BlockBehaviour.Properties properties) {
        RegistryObject<Block> block = BLOCKS.register(name, () -> new Block(properties));
        DTItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    public static RegistryObject<Block> registerSimpleBlock(String name, BlockBehaviour.Properties properties, Item.Properties itemProperties) {
        RegistryObject<Block> block = BLOCKS.register(name, () -> new Block(properties));
        DTItems.ITEMS.register(name, () -> new BlockItem(block.get(), itemProperties));
        return block;
    }

    public static RegistryObject<Block> registerBlock(String name, Supplier<Block> blockSupplier) {
        RegistryObject<Block> block = BLOCKS.register(name, blockSupplier);
        DTItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    static {
        if(ModList.get().isLoaded("mcmoddoll")){
            MEOW_MACHINE = registerBlock("meow_machine", MeowMachine::new);
            DTBlockEntity.MEOW_MACHINE_BLOCK_ENTITY = DTBlockEntity.BLOCK_ENTITY_TYPES.register("meow_machine_block_entity",() -> BlockEntityType.Builder.of(
                    MeowMachineBlockEntity::new,MEOW_MACHINE.get()).build(null));
        } else {
            // 未安装 mcmoddoll 时仍占位注册 meow_machine 方块（不注册物品栏图标），
            // 防止旧存档里的 meow_machine 在加载时被当作缺失方块丢弃；
            // 世界加载后由 MeowMachineMigration 统一替换为 essence_conversion_machine。
            MEOW_MACHINE = BLOCKS.register("meow_machine", () -> new Block(MACHINE_PROPERTIES));
        }
    }
}
