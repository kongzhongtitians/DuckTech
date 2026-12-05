package gd.rf.kongzhongtitian.DuckTech.items;

import gd.rf.kongzhongtitian.DuckTech.DuckTech;
import gd.rf.kongzhongtitian.DuckTech.entities.DTEntities;
import gd.rf.kongzhongtitian.DuckTech.items.armor.*;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class DTItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, DuckTech.MODID);

    //粉
    public static final RegistryObject<Item> IRON_DUST = registerSimpleItem("iron_dust");
    public static final RegistryObject<Item> GOLDEN_DUST = registerSimpleItem("golden_dust");
    public static final RegistryObject<Item> COPPER_DUST = registerSimpleItem("copper_dust");
    public static final RegistryObject<Item> ALUMINUM_DUST = registerSimpleItem("aluminum_dust");
    public static final RegistryObject<Item> LEAD_DUST = registerSimpleItem("lead_dust");
    public static final RegistryObject<Item> TIN_DUST = registerSimpleItem("tin_dust");
    public static final RegistryObject<Item> SILVER_DUST = registerSimpleItem("silver_dust");
    public static final RegistryObject<Item> BRONZE_DUST = registerSimpleItem("bronze_dust");
    public static final RegistryObject<Item> DIAMOND_DUST = registerSimpleItem("diamond_dust");

    //精华
    public static final RegistryObject<Item> CRUSHED_ESSENCE = registerSimpleItem("crushed_essence");
    public static final RegistryObject<Item> ADVANCE_CRUSHED_ESSENCE = registerSimpleItem("advance_crushed_essence");
    public static final RegistryObject<Item> AIR_ESSENCE = registerSimpleItem("air_essence");
    public static final RegistryObject<Item> BASIC_ESSENCE = registerSimpleItem("basic_essence");
    public static final RegistryObject<Item> VOID_ESSENCE = registerSimpleItem("void_essence");
    public static final RegistryObject<Item> THERMAL_ESSENCE = registerSimpleItem("thermal_essence");
    public static final RegistryObject<Item> FROZEN_ESSENCE = registerSimpleItem("frozen_essence");
    public static final RegistryObject<Item> DUCK_ESSENCE = registerSimpleItem("duck_essence");

    //精华粉网板-除基础
    public static final RegistryObject<Item> AIR_ESSENCE_DUST = registerSimpleItem("air_essence_dust");
    public static final RegistryObject<Item> AIR_ESSENCE_MESH = registerSimpleItem("air_essence_mesh");
    public static final RegistryObject<Item> AIR_ESSENCE_PLATE = registerSimpleItem("air_essence_plate");
    public static final RegistryObject<Item> VOID_ESSENCE_DUST = registerSimpleItem("void_essence_dust");
    public static final RegistryObject<Item> VOID_ESSENCE_MESH = registerSimpleItem("void_essence_mesh");
    public static final RegistryObject<Item> VOID_ESSENCE_PLATE = registerSimpleItem("void_essence_plate");
    public static final RegistryObject<Item> THERMAL_ESSENCE_DUST = registerSimpleItem("thermal_essence_dust");
    public static final RegistryObject<Item> THERMAL_ESSENCE_MESH = registerSimpleItem("thermal_essence_mesh");
    public static final RegistryObject<Item> THERMAL_ESSENCE_PLATE = registerSimpleItem("thermal_essence_plate");
    public static final RegistryObject<Item> FROZEN_ESSENCE_DUST = registerSimpleItem("frozen_essence_dust");
    public static final RegistryObject<Item> FROZEN_ESSENCE_MESH = registerSimpleItem("frozen_essence_mesh");
    public static final RegistryObject<Item> FROZEN_ESSENCE_PLATE = registerSimpleItem("frozen_essence_plate");
    public static final RegistryObject<Item> DUCK_ESSENCE_DUST = registerSimpleItem("duck_essence_dust");
    public static final RegistryObject<Item> DUCK_ESSENCE_MESH = registerSimpleItem("duck_essence_mesh");
    public static final RegistryObject<Item> DUCK_ESSENCE_PLATE = registerSimpleItem("duck_essence_plate");

    //齿轮
    public static final RegistryObject<Item> IRON_GEAR = registerSimpleItem("iron_gear");
    public static final RegistryObject<Item> GOLDEN_GEAR = registerSimpleItem("golden_gear");
    public static final RegistryObject<Item> GOLD_PLATED_GEAR = registerSimpleItem("gold_plated_gear");
    public static final RegistryObject<Item> TIN_GEAR = registerSimpleItem("tin_gear");

    //锭
    public static final RegistryObject<Item> LEAD_INGOT = registerSimpleItem("lead_ingot");
    public static final RegistryObject<Item> ALUMINUM_INGOT = registerSimpleItem("aluminum_ingot");
    public static final RegistryObject<Item> TIN_INGOT = registerSimpleItem("tin_ingot");
    public static final RegistryObject<Item> SILVER_INGOT = registerSimpleItem("silver_ingot");
    public static final RegistryObject<Item> BRONZE_INGOT = registerSimpleItem("bronze_ingot");

    //nugget
    public static final RegistryObject<Item> LEAD_NUGGET = registerSimpleItem("lead_nugget");
    public static final RegistryObject<Item> ALUMINUM_NUGGET = registerSimpleItem("aluminum_nugget");
    public static final RegistryObject<Item> TIN_NUGGET = registerSimpleItem("tin_nugget");
    public static final RegistryObject<Item> SILVER_NUGGET = registerSimpleItem("silver_nugget");
    public static final RegistryObject<Item> BRONZE_NUGGET = registerSimpleItem("bronze_nugget");

    //粗
    public static final RegistryObject<Item> RAW_LEAD = registerSimpleItem("raw_lead");
    public static final RegistryObject<Item> RAW_ALUMINUM = registerSimpleItem("raw_aluminum");
    public static final RegistryObject<Item> RAW_TIN = registerSimpleItem("raw_tin");
    public static final RegistryObject<Item> RAW_SILVER = registerSimpleItem("raw_silver");

    //板
    public static final RegistryObject<Item> IRON_PLATE = registerSimpleItem("iron_plate");
    public static final RegistryObject<Item> ALUMINUM_PLATE = registerSimpleItem("aluminum_plate");
    public static final RegistryObject<Item> TIN_PLATE = registerSimpleItem("tin_plate");
    public static final RegistryObject<Item> BRONZE_PLATE = registerSimpleItem("bronze_plate");

    //外壳
    public static final RegistryObject<Item> IRON_HULL = registerSimpleItem("iron_hull");
    public static final RegistryObject<Item> ALUMINUM_HULL = registerSimpleItem("aluminum_hull");
    public static final RegistryObject<Item> TIN_HULL = registerSimpleItem("tin_hull");
    public static final RegistryObject<Item> BRONZE_HULL = registerSimpleItem("bronze_hull");

    //精华相关-基础
    public static final RegistryObject<Item> BASIC_ESSENCE_DUST = registerSimpleItem("basic_essence_dust");
    public static final RegistryObject<Item> BASIC_ESSENCE_MESH = registerSimpleItem("basic_essence_mesh");
    public static final RegistryObject<Item> BASIC_ESSENCE_PLATE = registerSimpleItem("basic_essence_plate");

    //other
    public static final RegistryObject<ForgeSpawnEggItem> RUBBER_DUCK =
            ITEMS.register("rubber_duck",
                    () -> new ForgeSpawnEggItem(DTEntities.RUBBER_DUCK, 0xFFFFFF, 0xFFFFFF,
                            new Item.Properties()));
    public static final RegistryObject<Item> RUBBER = registerSimpleItem("rubber");
    public static final RegistryObject<Item> RUBBER_BUCKET = ITEMS.register("rubber_bucket",
            () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> YELLOW_RUBBER = registerSimpleItem("yellow_rubber");
    public static final RegistryObject<Item> DUCKTECH = registerSimpleItem("ducktech");
    public static final RegistryObject<Item> SPEED_UPGRADE = registerSimpleItem("speed_upgrade");
    public static final RegistryObject<Item> STACK_UPGRADE = registerSimpleItem("stack_upgrade");

    //塑料
    public static final RegistryObject<Item> PLASTIC_SHEET = registerSimpleItem("plastic_sheet");
    public static final RegistryObject<Item> PLASTIC_CLUMP = registerSimpleItem("plastic_clump");

    //耐久
    public static final RegistryObject<Item> FORGE_HAMMER = ITEMS.register("forge_hammer",
            () -> new Item(new Item.Properties().stacksTo(1).durability(64)));
    public static final RegistryObject<Item> SACRIFICIAL_KNIFE = ITEMS.register("sacrificial_knife",
            () -> new Item(new Item.Properties().stacksTo(1).durability(64)));

    //饮料
    public static final RegistryObject<Item> DUCK_JUICE = ITEMS.register("duck_juice",
            () -> new JuiceItem(new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(4)
                            .saturationMod(0.5F)
                            .alwaysEat()
                            .build())));
    public static final RegistryObject<Item> APPLE_JUICE = ITEMS.register("apple_juice",
            () -> new JuiceItem(new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(4)
                            .saturationMod(0.6F)
                            .alwaysEat()
                            .build())));
    public static final RegistryObject<Item> BAMBOO_JUICE = ITEMS.register("bamboo_juice",
            () -> new JuiceItem(new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(3)
                            .saturationMod(0.4F)
                            .alwaysEat()
                            .build())));
    public static final RegistryObject<Item> PUMPKIN_JUICE = ITEMS.register("pumpkin_juice",
            () -> new JuiceItem(new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(5)
                            .saturationMod(0.6F)
                            .alwaysEat()
                            .build())));
    public static final RegistryObject<Item> WATERMELON_JUICE = ITEMS.register("watermelon_juice",
            () -> new JuiceItem(new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(3)
                            .saturationMod(1.0F)
                            .alwaysEat()
                            .build())));
    public static final RegistryObject<Item> EGG_JUICE = ITEMS.register("egg_juice",
            () -> new JuiceItem(new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(5)
                            .saturationMod(0.7F)
                            .alwaysEat()
                            .build())));
    public static final RegistryObject<Item> KELP_JUICE = ITEMS.register("kelp_juice",
            () -> new JuiceItem(new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationMod(0.4F)
                            .alwaysEat()
                            .build())));
    public static final RegistryObject<Item> COCOA_BEAN_JUICE = ITEMS.register("cocoa_bean_juice",
            () -> new JuiceItem(new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(6)
                            .saturationMod(0.5F)
                            .alwaysEat()
                            .build())));
    public static final RegistryObject<Item> SUGAR_CANE_JUICE = ITEMS.register("sugar_cane_juice",
            () -> new JuiceItem(new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(2)
                            .saturationMod(0.8F)
                            .alwaysEat()
                            .build())));
    public static final RegistryObject<Item> WHEAT_JUICE = ITEMS.register("wheat_juice",
            () -> new JuiceItem(new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(4)
                            .saturationMod(0.7F)
                            .alwaysEat()
                            .build())));
    public static final RegistryObject<Item> BEETROOT_JUICE = ITEMS.register("beetroot_juice",
            () -> new JuiceItem(new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(3)
                            .saturationMod(0.8F)
                            .alwaysEat()
                            .build())));
    public static final RegistryObject<Item> POTATO_JUICE = ITEMS.register("potato_juice",
            () -> new JuiceItem(new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(3)
                            .saturationMod(0.6F)
                            .alwaysEat()
                            .build())));

    //盔甲（等级由 NBT "Level" 标签判定，1~3）
    public static final RegistryObject<Item> BASIC_ESSENCE_HELMET = ITEMS.register("basic_essence_helmet",
            () -> new BasicEssenceArmorItem(DTArmorMaterial.BASIC_ESSENCE, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> BASIC_ESSENCE_CHESTPLATE = ITEMS.register("basic_essence_chestplate",
            () -> new BasicEssenceArmorItem(DTArmorMaterial.BASIC_ESSENCE, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> BASIC_ESSENCE_LEGGINGS = ITEMS.register("basic_essence_leggings",
            () -> new BasicEssenceArmorItem(DTArmorMaterial.BASIC_ESSENCE, ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> BASIC_ESSENCE_BOOTS = ITEMS.register("basic_essence_boots",
            () -> new BasicEssenceArmorItem(DTArmorMaterial.BASIC_ESSENCE, ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> FROZEN_ESSENCE_HELMET = ITEMS.register("frozen_essence_helmet",
            () -> new FrozenEssenceArmorItem(DTArmorMaterial.FROZEN_ESSENCE, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> FROZEN_ESSENCE_CHESTPLATE = ITEMS.register("frozen_essence_chestplate",
            () -> new FrozenEssenceArmorItem(DTArmorMaterial.FROZEN_ESSENCE, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> FROZEN_ESSENCE_LEGGINGS = ITEMS.register("frozen_essence_leggings",
            () -> new FrozenEssenceArmorItem(DTArmorMaterial.FROZEN_ESSENCE, ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> FROZEN_ESSENCE_BOOTS = ITEMS.register("frozen_essence_boots",
            () -> new FrozenEssenceArmorItem(DTArmorMaterial.FROZEN_ESSENCE, ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1)));

    // === 四种金属（锡/铝/铅/银）的工具与盔甲，纹理位于 textures/item/0/ ===

    private static void registerMetalGear(String prefix, Tier tier, ArmorMaterial armor) {
        // 工具：剑 / 斧 / 镐 / 铲 / 锄
        ITEMS.register(prefix + "_sword",
                () -> new SwordItem(tier, 3, -2.4F, new Item.Properties().stacksTo(1)));
        ITEMS.register(prefix + "_axe",
                () -> new AxeItem(tier, 6.0F, -3.0F, new Item.Properties().stacksTo(1)));
        ITEMS.register(prefix + "_pickaxe",
                () -> new PickaxeItem(tier, 1, -2.8F, new Item.Properties().stacksTo(1)));
        ITEMS.register(prefix + "_shovel",
                () -> new ShovelItem(tier, 1.5F, -3.0F, new Item.Properties().stacksTo(1)));
        ITEMS.register(prefix + "_hoe",
                () -> new HoeItem(tier, -2, -1.0F, new Item.Properties().stacksTo(1)));
        // 盔甲：头盔 / 胸甲 / 护腿 / 靴子
        ITEMS.register(prefix + "_helmet",
                () -> new ArmorItem(armor, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1)));
        ITEMS.register(prefix + "_chestplate",
                () -> new ArmorItem(armor, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1)));
        ITEMS.register(prefix + "_leggings",
                () -> new ArmorItem(armor, ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1)));
        ITEMS.register(prefix + "_boots",
                () -> new ArmorItem(armor, ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1)));
    }

    static {
        registerMetalGear("tin", DTMetalTier.TIN, MetalArmorMaterial.TIN);
        registerMetalGear("aluminum", DTMetalTier.ALUMINUM, MetalArmorMaterial.ALUMINUM);
        registerMetalGear("lead", DTMetalTier.LEAD, MetalArmorMaterial.LEAD);
        registerMetalGear("silver", DTMetalTier.SILVER, MetalArmorMaterial.SILVER);
    }

    public static RegistryObject<Item> registerSimpleItem(String itemName){
        return ITEMS.register(itemName , ()-> new Item(new Item.Properties()));
    }
}
