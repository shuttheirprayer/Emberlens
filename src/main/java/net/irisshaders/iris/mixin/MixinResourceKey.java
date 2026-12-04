package net.irisshaders.iris.mixin;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.irisshaders.iris.uniforms.BiomeUniforms;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ResourceKey.class)
public class MixinResourceKey {
	@SuppressWarnings("unchecked")
	@Inject(method = "create(Lnet/minecraft/resources/ResourceLocation;Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/resources/ResourceKey;", at = @At("RETURN"))
	private static void iris$registerBiome(ResourceLocation registryName, ResourceLocation location, CallbackInfoReturnable<ResourceKey<?>> cir) {
		if (!registryName.getNamespace().equals("minecraft") || !registryName.getPath().equals("worldgen/biome")) {
			return;
		}

		Object2IntMap<ResourceKey<Biome>> biomeMap = BiomeUniforms.getBiomeMap();
		synchronized (biomeMap) {
			biomeMap.putIfAbsent((ResourceKey<Biome>) cir.getReturnValue(), biomeMap.size());
		}
	}
}
