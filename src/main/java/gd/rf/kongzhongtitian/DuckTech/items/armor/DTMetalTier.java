package gd.rf.kongzhongtitian.DuckTech.items.armor;

import gd.rf.kongzhongtitian.DuckTech.items.DTItems;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import java.util.function.Supplier;

public class DTMetalTier implements Tier {
    private final int uses;
    private final float speed;
    private final float attackDamageBonus;
    private final int level;
    private final int enchantmentValue;
    private final Supplier<Ingredient> repairIngredient;

    public DTMetalTier(int uses, float speed, float attackDamageBonus, int level,
                       int enchantmentValue, Supplier<Ingredient> repairIngredient) {
        this.uses = uses;
        this.speed = speed;
        this.attackDamageBonus = attackDamageBonus;
        this.level = level;
        this.enchantmentValue = enchantmentValue;
        this.repairIngredient = repairIngredient;
    }

    @Override
    public int getUses() {
        return uses;
    }

    @Override
    public float getSpeed() {
        return speed;
    }

    @Override
    public float getAttackDamageBonus() {
        return attackDamageBonus;
    }

    @Override
    public int getLevel() {
        return level;
    }

    @Override
    public int getEnchantmentValue() {
        return enchantmentValue;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return repairIngredient.get();
    }

    // 静态常量，这里用 () -> 延迟求值！！不要直接 .get()
    public static final DTMetalTier TIN = new DTMetalTier(
            100, 4.0F, 1.0F, 1, 12,
            () -> Ingredient.of(DTItems.TIN_INGOT.get())
    );

    public static final DTMetalTier ALUMINUM = new DTMetalTier(
            220, 5.0F, 1.0F, 2, 12,
            () -> Ingredient.of(DTItems.ALUMINUM_INGOT.get())
    );

    public static final DTMetalTier LEAD = new DTMetalTier(
            150, 3.5F, 1.0F, 1, 8,
            () -> Ingredient.of(DTItems.LEAD_INGOT.get())
    );

    public static final DTMetalTier SILVER = new DTMetalTier(
            280, 6.0F, 2.0F, 2, 20,
            () -> Ingredient.of(DTItems.SILVER_INGOT.get())
    );
}
