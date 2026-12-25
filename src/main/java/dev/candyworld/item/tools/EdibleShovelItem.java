package dev.candyworld.item.tools;

import dev.candyworld.interfaces.IItemToolEdible;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class EdibleShovelItem extends ShovelItem implements IItemToolEdible {

	public EdibleShovelItem(Tier tier, float attackDamage, float attackSpeed, Properties builder) {
		super(tier, builder.durability(tier.getUses()).attributes(ShovelItem.createAttributes(tier, attackDamage, attackSpeed)));
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		Player player = context.getPlayer();
		ItemStack stack = context.getItemInHand();
		FoodProperties food = stack.getFoodProperties(player);
		if (player != null && player.isShiftKeyDown() && food != null && player.canEat(food.canAlwaysEat())) {
			return InteractionResult.PASS;
		}
		return super.useOn(context);
	}

	@Override
	public int getUseDuration(ItemStack stack, LivingEntity entity) {
		return 32;
	}

	@Override
	public UseAnim getUseAnimation(ItemStack stack) {
		return UseAnim.EAT;
	}

	@Override
	public InteractionResultHolder<ItemStack> use(Level worldIn, Player playerIn, InteractionHand handIn) {
		return IItemToolEdible.super.onItemRightClick(worldIn, playerIn, handIn);
	}

	@Override
	public ItemStack finishUsingItem(ItemStack stack, Level worldIn, LivingEntity entityLiving) {
		return IItemToolEdible.super.onItemUseFinish(stack, worldIn, entityLiving);
	}
}
