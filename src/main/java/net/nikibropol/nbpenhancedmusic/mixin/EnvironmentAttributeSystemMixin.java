package net.nikibropol.nbpenhancedmusic.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.attribute.EnvironmentAttributeSystem;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.LevelAccessor;
import net.nikibropol.nbpenhancedmusic.sound.ModAmbientSounds;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnvironmentAttributeSystem.class)
public class EnvironmentAttributeSystemMixin {
    @Inject(method = "addStaticLayers", at = @At(value = "INVOKE", shift = At.Shift.AFTER,
            target = "Lnet/minecraft/world/attribute/EnvironmentAttributeSystem;addBiomeLayer(Lnet/minecraft/world/attribute/EnvironmentAttributeSystem$Builder;Lnet/minecraft/core/HolderLookup;Lnet/minecraft/world/level/biome/BiomeResolver;)V"))
    private static void nbp$music(EnvironmentAttributeSystem.Builder builder, LevelAccessor level, CallbackInfo ci) {
        if (!(level instanceof ClientLevel)) return;
        builder.addPositionalLayer(EnvironmentAttributes.BACKGROUND_MUSIC, (music, pos, weights) ->
                ModAmbientSounds.music(level.getBiome(BlockPos.containing(pos)), music));
        builder.addPositionalLayer(EnvironmentAttributes.MUSIC_VOLUME, (volume, pos, weights) ->
                ModAmbientSounds.volume(level.getBiome(BlockPos.containing(pos)), volume));
    }
}