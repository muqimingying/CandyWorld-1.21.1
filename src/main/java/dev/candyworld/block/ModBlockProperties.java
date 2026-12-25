package dev.candyworld.block;

import dev.candyworld.enums.EnumChocolate;
import dev.candyworld.enums.EnumGummy;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;

public class ModBlockProperties {
	public static final EnumProperty<EnumChocolate> CHOCOLATE_TYPE = EnumProperty.create("type", EnumChocolate.class);
	public static final EnumProperty<EnumGummy> GUMMY_TYPE = EnumProperty.create("type", EnumGummy.class);
	public static final BooleanProperty IS_SUGAR_VARIANT = BooleanProperty.create("sugar_variant");
}
