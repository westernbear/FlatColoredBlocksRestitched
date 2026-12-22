package mod.flatcoloredblocks.mixin;

import dev.architectury.platform.Platform;
import java.util.List;
import java.util.Set;
import mod.flatcoloredblocks.compat.ChiselsAndBitsCompat;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public final class FlatColoredBlocksMixinPlugin implements IMixinConfigPlugin {
	@Override
	public void onLoad(String mixinPackage) {}

	@Override
	public String getRefMapperConfig() {
		return null;
	}

	@Override
	public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
		if (mixinClassName.endsWith("LegacyBlockFixMixins$ChiselsAndBitsMixin")) {
			return isModLoaded(ChiselsAndBitsCompat.MOD_ID);
		}
		if (mixinClassName.endsWith("BeaconBlockEntityMixin")) {
			return !isNeoForge();
		}
		if (mixinClassName.endsWith("BeaconBlockEntityNeoForgeMixin")) {
			return isNeoForge();
		}
		return true;
	}

	private static boolean isNeoForge() {
		try {
			return Platform.isNeoForge();
		} catch (RuntimeException | LinkageError ignored) {
			return false;
		}
	}

	private static boolean isModLoaded(String modId) {
		try {
			return Platform.isModLoaded(modId);
		} catch (RuntimeException | LinkageError ignored) {
			// NeoForge prepares mixins before ModList is initialized; consult the loading mod list instead.
		}
		try {
			Class<?> loadingModListClass = Class.forName("net.neoforged.fml.loading.LoadingModList");
			Object loadingModList = loadingModListClass.getMethod("get").invoke(null);
			return loadingModList != null
					&& loadingModListClass
							.getMethod("getModFileById", String.class)
							.invoke(loadingModList, modId)
							!= null;
		} catch (ReflectiveOperationException | LinkageError ignored) {
			return false;
		}
	}

	@Override
	public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}

	@Override
	public List<String> getMixins() {
		return null;
	}

	@Override
	public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

	@Override
	public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
