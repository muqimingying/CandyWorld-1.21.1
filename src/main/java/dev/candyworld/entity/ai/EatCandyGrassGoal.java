package dev.candyworld.entity.ai;

import dev.candyworld.entity.CandySheepEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.predicate.BlockStatePredicate;

import java.util.EnumSet;
import java.util.function.Predicate;

public class EatCandyGrassGoal extends Goal {
	private static final Predicate<BlockState> IS_TALL_GRASS = BlockStatePredicate.forBlock(dev.candyworld.registry.ModBlocks.COTTON_CANDY_PLANT.get());
	private final Mob grassEaterEntity;
	private final Level entityWorld;
	private int eatingGrassTimer;

	public EatCandyGrassGoal(Mob grassEaterEntity) {
		this.grassEaterEntity = grassEaterEntity;
		this.entityWorld = grassEaterEntity.level();
		this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK, Goal.Flag.JUMP));
	}

	@Override
	public boolean canUse() {
		if (this.grassEaterEntity.getRandom().nextInt(this.grassEaterEntity.isBaby() ? 50 : 1000) != 0) {
			return false;
		}
		BlockPos blockpos = this.grassEaterEntity.blockPosition();
		if (IS_TALL_GRASS.test(this.entityWorld.getBlockState(blockpos))) {
			return true;
		}
		return this.entityWorld.getBlockState(blockpos.below()).is(dev.candyworld.registry.ModBlocks.CANDY_GRASS_BLOCK.get());
	}

	@Override
	public void start() {
		this.eatingGrassTimer = 40;
		this.entityWorld.broadcastEntityEvent(this.grassEaterEntity, (byte) 10);
		this.grassEaterEntity.getNavigation().stop();
	}

	@Override
	public void stop() {
		this.eatingGrassTimer = 0;
	}

	@Override
	public boolean canContinueToUse() {
		return this.eatingGrassTimer > 0;
	}

	public int getEatingGrassTimer() {
		return this.eatingGrassTimer;
	}

	@Override
	public void tick() {
		this.eatingGrassTimer = Math.max(0, this.eatingGrassTimer - 1);
		if (this.eatingGrassTimer == 4) {
			BlockPos blockpos = this.grassEaterEntity.blockPosition();
			if (IS_TALL_GRASS.test(this.entityWorld.getBlockState(blockpos))) {
				if (net.neoforged.neoforge.event.EventHooks.canEntityGrief(this.entityWorld, this.grassEaterEntity)) {
					this.entityWorld.destroyBlock(blockpos, false);
				}
				if (this.grassEaterEntity instanceof CandySheepEntity sheep) {
					sheep.ate();
				}
			} else {
				BlockPos blockpos1 = blockpos.below();
				if (this.entityWorld.getBlockState(blockpos1).is(dev.candyworld.registry.ModBlocks.CANDY_GRASS_BLOCK.get())) {
					if (net.neoforged.neoforge.event.EventHooks.canEntityGrief(this.entityWorld, this.grassEaterEntity)) {
						this.entityWorld.levelEvent(2001, blockpos1, Block.getId(dev.candyworld.registry.ModBlocks.COTTON_CANDY_LEAVES.get().defaultBlockState()));
						this.entityWorld.setBlock(blockpos1, dev.candyworld.registry.ModBlocks.MILK_BROWNIE_BLOCK.get().defaultBlockState(), 2);
					}
					if (this.grassEaterEntity instanceof CandySheepEntity sheep) {
						sheep.ate();
					}
				}
			}
		}
	}
}
