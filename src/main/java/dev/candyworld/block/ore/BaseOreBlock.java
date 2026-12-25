package dev.candyworld.block.ore;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/**
 * XP hook for NeoForge 1.21.1 (ore XP is no longer a BlockBehaviour method).
 */
public abstract class BaseOreBlock extends Block {
	private final int minXp;
	private final int maxXp;

	public BaseOreBlock(int minXp, int maxXp, Properties properties) {
		super(properties);
		this.minXp = minXp;
		this.maxXp = maxXp;
	}

	@Override
	public int getExpDrop(BlockState state, LevelAccessor level, BlockPos pos, BlockEntity blockEntity, Entity breaker, ItemStack tool) {
		if (level instanceof net.minecraft.server.level.ServerLevel serverLevel && tool != null && !tool.isEmpty()) {
			var registry = serverLevel.registryAccess().registryOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT);
			int silk = net.minecraft.world.item.enchantment.EnchantmentHelper.getItemEnchantmentLevel(registry.getHolderOrThrow(Enchantments.SILK_TOUCH), tool);
			if (silk > 0) {
				return 0;
			}
			int fortune = net.minecraft.world.item.enchantment.EnchantmentHelper.getItemEnchantmentLevel(registry.getHolderOrThrow(Enchantments.FORTUNE), tool);
			return Mth.nextInt(RandomSource.create(), minXp, maxXp + fortune);
		}
		return Mth.nextInt(RandomSource.create(), minXp, maxXp);
	}
}
