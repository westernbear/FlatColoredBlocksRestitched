package mod.flatcoloredblocks.neoforge;

import mod.flatcoloredblocks.FlatColoredBlocks;
import mod.flatcoloredblocks.client.GuiColoredBlockCrafter;
import mod.flatcoloredblocks.client.neoforge.ClientPlatformImpl;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@Mod(FlatColoredBlocks.MOD_ID)
public final class FlatColoredBlocksNeoForge {
	public FlatColoredBlocksNeoForge(IEventBus modEventBus) {
		FlatColoredBlocks.init();
		modEventBus.addListener(NeoForgeRegistryFlush::onRegister);
		if (FMLEnvironment.getDist() == Dist.CLIENT) {
			modEventBus.addListener(this::registerMenuScreens);
			modEventBus.addListener(this::registerBlockTintSources);
		}
	}

	private void registerMenuScreens(RegisterMenuScreensEvent event) {
		event.register(FlatColoredBlocks.CRAFTER_MENU, GuiColoredBlockCrafter::new);
		ClientPlatformImpl.registerColorsAndModels();
	}

	private void registerBlockTintSources(RegisterColorHandlersEvent.BlockTintSources event) {
		ClientPlatformImpl.registerBlockTintSources(event);
	}
}
