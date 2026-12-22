package mod.flatcoloredblocks.client.neoforge;

import java.util.List;
import java.util.Set;
import mod.flatcoloredblocks.FlatColoredBlocks;
import mod.flatcoloredblocks.block.BlockFlatColored;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

/**
 * NeoForge client color/model registration.
 * Block models are asset-driven; block tints mirror the Fabric color registration.
 */
public final class ClientPlatformImpl {
	public static void registerColorsAndModels() {
		FlatColoredBlocks.LOGGER.debug("NeoForge client color/model hooks ready (asset-driven)");
	}

	public static void registerBlockTintSources(RegisterColorHandlersEvent.BlockTintSources event) {
		for (BlockFlatColored block : FlatColoredBlocks.BLOCKS) {
			event.register(List.of(new BlockTintSource() {
				@Override
				public int color(BlockState state) {
					return block.colorFromState(state);
				}

				@Override
				public Set<Property<?>> relevantProperties() {
					return Set.of(block.shadeProperty());
				}
			}), block);
		}
	}
}
