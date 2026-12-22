package mod.flatcoloredblocks.platform.fabric;

import mod.flatcoloredblocks.registry.ModRegistry;
import net.minecraft.core.Registry;

@SuppressWarnings("unused")
public final class RegistryFlushImpl {
	private RegistryFlushImpl() {}

	@SuppressWarnings({"unchecked", "rawtypes"})
	public static void flush() {
		for (ModRegistry.Entry<?> entry : ModRegistry.entries()) {
			if (entry.isRegistered()) {
				continue;
			}
			Registry.register(
					(Registry) entry.registrar().registry(),
					entry.id(),
					entry.value().get());
			entry.markRegistered();
		}
	}
}
