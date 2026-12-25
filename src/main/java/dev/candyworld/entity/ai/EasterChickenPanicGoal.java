package dev.candyworld.entity.ai;

import dev.candyworld.entity.EasterChickenEntity;
import net.minecraft.world.entity.ai.goal.PanicGoal;

/**
 * Panic AI that also runs while the chicken is about to explode.
 */
public class EasterChickenPanicGoal extends PanicGoal {
	private final EasterChickenEntity creature;

	public EasterChickenPanicGoal(EasterChickenEntity creature, double speedModifier) {
		super(creature, speedModifier);
		this.creature = creature;
	}

	@Override
	public boolean canUse() {
		if (this.creature.explodeWhenDone) {
			return this.findRandomPosition();
		}
		return super.canUse();
	}

	@Override
	public boolean canContinueToUse() {
		if (!this.creature.getNavigation().isDone()) {
			return true;
		}
		return this.creature.explodeWhenDone;
	}
}
