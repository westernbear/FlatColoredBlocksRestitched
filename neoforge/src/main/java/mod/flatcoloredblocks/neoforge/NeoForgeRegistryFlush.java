package mod.flatcoloredblocks.neoforge;

import mod.flatcoloredblocks.registry.ModRegistry;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.registries.RegisterEvent;

/** Replays queued {@link ModRegistry} entries inside NeoForge's per-registry registration event. */
public final class NeoForgeRegistryFlush {
	private NeoForgeRegistryFlush() {}

	@SuppressWarnings({"unchecked", "rawtypes"})
	public static void onRegister(RegisterEvent event) {
		for (ModRegistry.Entry<?> entry : ModRegistry.entries()) {
			if (event.getRegistryKey().equals(entry.registrar().key())) {
				event.register((ResourceKey) entry.registrar().key(), entry.id(), entry.value());
			}
		}
	}
}
