package dev.candyworld.registry;

import dev.candyworld.CandyWorld;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Entities are implemented in phase 2; the registry exists so the main class can register it.
 */
public final class ModEntities {
	public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, CandyWorld.MODID);
}
