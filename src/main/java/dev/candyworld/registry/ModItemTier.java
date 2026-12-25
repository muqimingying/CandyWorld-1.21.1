package dev.candyworld.registry;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.util.LazyLoadedValue;

import java.util.function.Supplier;

public enum ModItemTier implements Tier {
	CHOCOLATE(2, 750, 7.0F, 2.5F, 25, BlockTags.INCORRECT_FOR_IRON_TOOL, () -> Ingredient.of(ModTags.CHOCOLATE_BARS)),
	COTTON_CANDY(1, 5, 15.0F, 5.0F, 65, BlockTags.INCORRECT_FOR_STONE_TOOL, () -> Ingredient.of(ModTags.CHOCOLATE_BARS));

	private final int harvestLevel;
	private final int maxUses;
	private final float efficiency;
	private final float attackDamage;
	private final int enchantability;
	private final net.minecraft.tags.TagKey<net.minecraft.world.level.block.Block> incorrectBlocksForDrops;
	private final LazyLoadedValue<Ingredient> repairMaterial;

	ModItemTier(int harvestLevelIn, int maxUsesIn, float efficiencyIn, float attackDamageIn, int enchantabilityIn, net.minecraft.tags.TagKey<net.minecraft.world.level.block.Block> incorrectBlocksForDrops, Supplier<Ingredient> repairMaterialIn) {
		this.harvestLevel = harvestLevelIn;
		this.maxUses = maxUsesIn;
		this.efficiency = efficiencyIn;
		this.attackDamage = attackDamageIn;
		this.enchantability = enchantabilityIn;
		this.incorrectBlocksForDrops = incorrectBlocksForDrops;
		this.repairMaterial = new LazyLoadedValue<>(repairMaterialIn);
	}

	@Override
	public int getUses() {
		return this.maxUses;
	}

	@Override
	public float getSpeed() {
		return this.efficiency;
	}

	@Override
	public float getAttackDamageBonus() {
		return this.attackDamage;
	}

	@Override
	public net.minecraft.tags.TagKey<net.minecraft.world.level.block.Block> getIncorrectBlocksForDrops() {
		return this.incorrectBlocksForDrops;
	}

	@Override
	public int getEnchantmentValue() {
		return this.enchantability;
	}

	@Override
	public Ingredient getRepairIngredient() {
		return this.repairMaterial.get();
	}
}
