package dev.candyworld.block.fluid;

import dev.candyworld.CandyWorld;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModFluids {
	public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, CandyWorld.MODID);
	public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, CandyWorld.MODID);

	public static final DeferredHolder<FluidType, FluidType> CHOCOLATE_TYPE = FLUID_TYPES.register("liquid_chocolate",
			() -> new FluidType(FluidType.Properties.create().density(1030).temperature(315)));
	public static final DeferredHolder<FluidType, FluidType> CANDY_TYPE = FLUID_TYPES.register("liquid_candy",
			() -> new FluidType(FluidType.Properties.create().density(2000).viscosity(3000).lightLevel(12).temperature(1000)));

	public static final BaseFlowingFluid.Properties FLUID_CHOCOLATE_PROPERTIES = new BaseFlowingFluid.Properties(
			CHOCOLATE_TYPE,
			ModFluids::chocolateSource,
			ModFluids::chocolateFlowing
	);
	public static final BaseFlowingFluid.Properties FLUID_CANDY_PROPERTIES = new BaseFlowingFluid.Properties(
			CANDY_TYPE,
			ModFluids::candySource,
			ModFluids::candyFlowing
	);

	public static DeferredHolder<Fluid, BaseFlowingFluid.Source> LIQUID_CHOCOLATE_SOURCE;
	public static DeferredHolder<Fluid, BaseFlowingFluid.Flowing> LIQUID_CHOCOLATE_FLOWING;
	public static DeferredHolder<Fluid, BaseFlowingFluid.Source> LIQUID_CANDY_SOURCE;
	public static DeferredHolder<Fluid, BaseFlowingFluid.Flowing> LIQUID_CANDY_FLOWING;

	static {
		LIQUID_CHOCOLATE_SOURCE = FLUIDS.register("fluid_chocolate_source", () -> new BaseFlowingFluid.Source(FLUID_CHOCOLATE_PROPERTIES));
		LIQUID_CHOCOLATE_FLOWING = FLUIDS.register("fluid_chocolate_flowing", () -> new BaseFlowingFluid.Flowing(FLUID_CHOCOLATE_PROPERTIES));
		LIQUID_CANDY_SOURCE = FLUIDS.register("fluid_candy_source", () -> new BaseFlowingFluid.Source(FLUID_CANDY_PROPERTIES));
		LIQUID_CANDY_FLOWING = FLUIDS.register("fluid_candy_flowing", () -> new BaseFlowingFluid.Flowing(FLUID_CANDY_PROPERTIES));
	}

	private static Fluid chocolateSource() { return LIQUID_CHOCOLATE_SOURCE.get(); }
	private static Fluid chocolateFlowing() { return LIQUID_CHOCOLATE_FLOWING.get(); }
	private static Fluid candySource() { return LIQUID_CANDY_SOURCE.get(); }
	private static Fluid candyFlowing() { return LIQUID_CANDY_FLOWING.get(); }

	public static FlowingFluid chocolate() {
		return LIQUID_CHOCOLATE_SOURCE.get();
	}

	public static FlowingFluid candy() {
		return LIQUID_CANDY_SOURCE.get();
	}
}
