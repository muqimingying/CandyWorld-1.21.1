package dev.candyworld.item.teleporter;

import dev.candyworld.CandyWorld;
import dev.candyworld.registry.ModBlocks;
import dev.candyworld.registry.ModDimension;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;

/**
 * Port of the 1.17.1 ITeleporter implementation to the 1.21 DimensionTransition API.
 */
public class CustomTeleporter {

	public static Vec3 findTargetPos(ServerPlayer player, ServerLevel destWorld, boolean toCandyWorld) {
		BlockPos pos = player.blockPosition();
		if (toCandyWorld) {
			// scan downwards from the top of the world at the player's current x/z
			BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos(pos.getX(), destWorld.getMaxBuildHeight() - 1, pos.getZ());
			for (int y = destWorld.getMaxBuildHeight() - 1; y >= destWorld.getMinBuildHeight(); y--) {
				mutable.setY(y);
				if (!destWorld.getBlockState(mutable).isAir()) {
					pos = mutable.immutable();
					break;
				}
			}
		} else {
			BlockPos respawnPos = player.getRespawnPosition();
			if (respawnPos != null && player.getRespawnDimension() == Level.OVERWORLD) {
				var respawn = destWorld.getBlockState(respawnPos).getRespawnPosition(EntityType.PLAYER, destWorld, respawnPos, player.getRespawnAngle());
				if (respawn.isPresent()) {
					return respawn.get().position();
				}
			}
			pos = destWorld.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, destWorld.getSharedSpawnPos());
		}
		return Vec3.atBottomCenterOf(pos);
	}

	/**
	 * Makes sure the landing spot in the Candy World is not inside liquid and has a solid platform.
	 */
	public static void prepareLanding(ServerLevel destWorld, Vec3 pos) {
		BlockPos blockpos = BlockPos.containing(pos);
		if (!destWorld.getFluidState(blockpos).isEmpty() || !destWorld.getFluidState(blockpos.above()).isEmpty()) {
			BlockPos.betweenClosed(blockpos.getX() - 1, blockpos.getY() - 1, blockpos.getZ() - 1, blockpos.getX() + 1, blockpos.getY() - 1, blockpos.getZ() + 1).forEach(p -> {
				if (!destWorld.getFluidState(p).isEmpty() || destWorld.getBlockState(p).getDestroySpeed(destWorld, p) >= 0) {
					destWorld.setBlockAndUpdate(p, ModBlocks.CRYSTALLIZED_SUGAR.get().defaultBlockState());
				}
			});
			destWorld.setBlockAndUpdate(blockpos, Blocks.AIR.defaultBlockState());
			destWorld.setBlockAndUpdate(blockpos.above(), Blocks.AIR.defaultBlockState());
		}
	}

	public static void teleportToDimension(Level worldIn, ServerPlayer player, ResourceKey<Level> dimension) {
		if (player.isAlive() && !worldIn.isClientSide()) {
			if (!player.isPassenger() && !player.isVehicle()) {
				MinecraftServer server = player.getServer();
				ServerLevel destinationWorld = server != null ? server.getLevel(dimension) : null;
				if (destinationWorld == null) {
					CandyWorld.LOGGER.error("Destination invalid {} isn't known (is the candy_world dimension JSON installed?)", dimension.location());
					return;
				}

				boolean toCandyWorld = dimension == ModDimension.CANDY_WORLD;
				Vec3 target = findTargetPos(player, destinationWorld, toCandyWorld);
				if (toCandyWorld) {
					prepareLanding(destinationWorld, target);
				}
				player.changeDimension(new DimensionTransition(destinationWorld, target, Vec3.ZERO, player.getYRot(), player.getXRot(), false, DimensionTransition.DO_NOTHING));
			}
		}
	}
}
