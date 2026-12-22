package mod.flatcoloredblocks.registry;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

/**
 * Loader-neutral registry queue. Fabric flushes entries immediately during mod initialization;
 * NeoForge replays them from {@code RegisterEvent} because its built-in registries are frozen
 * during mod construction.
 */
public final class ModRegistry {
	public static final Registrar<Block> BLOCKS =
			new Registrar<>(Registries.BLOCK, () -> BuiltInRegistries.BLOCK);
	public static final Registrar<Item> ITEMS =
			new Registrar<>(Registries.ITEM, () -> BuiltInRegistries.ITEM);
	public static final Registrar<MenuType<?>> MENU_TYPES =
			new Registrar<>(Registries.MENU, () -> BuiltInRegistries.MENU);
	public static final Registrar<CreativeModeTab> CREATIVE_MODE_TABS =
			new Registrar<>(Registries.CREATIVE_MODE_TAB, () -> BuiltInRegistries.CREATIVE_MODE_TAB);

	private static final List<Entry<?>> ENTRIES = new ArrayList<>();

	private ModRegistry() {}

	public static <T, V extends T> void add(Registrar<T> registrar, Identifier id, Supplier<V> value) {
		ENTRIES.add(new Entry<>(registrar, id, value::get));
	}

	public static List<Entry<?>> entries() {
		return List.copyOf(ENTRIES);
	}

	public static final class Entry<T> {
		private final Registrar<T> registrar;
		private final Identifier id;
		private final Supplier<T> value;
		private boolean registered;

		private Entry(Registrar<T> registrar, Identifier id, Supplier<T> value) {
			this.registrar = registrar;
			this.id = id;
			this.value = value;
		}

		public Registrar<T> registrar() {
			return registrar;
		}

		public Identifier id() {
			return id;
		}

		public Supplier<T> value() {
			return value;
		}

		public boolean isRegistered() {
			return registered;
		}

		public void markRegistered() {
			registered = true;
		}
	}

	public static final class Registrar<T> {
		private final ResourceKey<? extends Registry<T>> key;
		private final Supplier<Registry<T>> registry;

		private Registrar(ResourceKey<? extends Registry<T>> key, Supplier<Registry<T>> registry) {
			this.key = key;
			this.registry = registry;
		}

		public ResourceKey<? extends Registry<T>> key() {
			return key;
		}

		public Registry<T> registry() {
			return registry.get();
		}
	}
}
