package dev.candyworld.item.teleporter;

import dev.candyworld.config.CandyConfig;
import dev.candyworld.registry.ModDimension;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TeleporterItem extends Item {

	public TeleporterItem(Properties properties) {
		super(properties);
	}

	@Override
	public boolean isFoil(ItemStack stack) {
		return true;
	}

	@Override
	public int getUseDuration(ItemStack stack, LivingEntity entity) {
		return 32;
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level world, LivingEntity entity) {
		FoodProperties food = stack.getFoodProperties(entity);
		if (food != null) {
			world.playSound(null, entity.getX(), entity.getY(), entity.getZ(), entity.getEatingSound(stack), SoundSource.NEUTRAL, 1.0F, 1.0F + (world.random.nextFloat() - world.random.nextFloat()) * 0.4F);
			for (FoodProperties.PossibleEffect possible : food.effects()) {
				if (world.random.nextFloat() < possible.probability()) {
					entity.addEffect(possible.effect());
				}
			}
			if (entity instanceof Player player) {
				player.getFoodData().eat(food.nutrition(), food.saturation());
				player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
				if (player instanceof ServerPlayer serverPlayer && (CandyConfig.COMMON.disableTeleporter.get() || world.dimension() == ModDimension.CANDY_WORLD)) {
					CriteriaTriggers.CONSUME_ITEM.trigger(serverPlayer, stack);
				}
			}

			boolean inCandyWorld = world.dimension() == ModDimension.CANDY_WORLD;
			boolean creativePlayer = entity instanceof Player p && p.getAbilities().instabuild;
			// the candy is not consumed when it is used to travel to the Candy World
			if (!(entity instanceof Player) || (inCandyWorld && !creativePlayer) || CandyConfig.COMMON.disableTeleporter.get()) {
				stack.shrink(1);
			}
		}
		if (!world.isClientSide() && entity instanceof ServerPlayer player && !CandyConfig.COMMON.disableTeleporter.get()) {
			if (world.dimension() == ModDimension.CANDY_WORLD) {
				CustomTeleporter.teleportToDimension(world, player, Level.OVERWORLD);
			} else {
				CustomTeleporter.teleportToDimension(world, player, ModDimension.CANDY_WORLD);
			}
		}
		return stack;
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
		ItemStack itemstack = player.getItemInHand(hand);
		player.startUsingItem(hand);
		return new InteractionResultHolder<>(net.minecraft.world.InteractionResult.SUCCESS, itemstack);
	}
}
