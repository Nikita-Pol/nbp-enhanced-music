package net.nikibropol.nbpenhancedmusic.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.resources.Identifier;
import net.nikibropol.nbpenhancedmusic.NBPEnhancedMusic;
import net.nikibropol.nbpenhancedmusic.config.ModConfig;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Sound.class)
public class SoundMixin {
    @Shadow
    @Final
    private Identifier location;

    // how often the mod tracks are chosen among vanilla music
    @ModifyReturnValue(method = "getWeight", at = @At("RETURN"))
    private int nbp$trackWeight(int original) {
        String namespace = this.location.getNamespace();
        // Dreamscape playlists of Vanilla Plus also use a track from here, so weights must be equal
        return namespace.equals(NBPEnhancedMusic.MOD_ID) || namespace.equals("nbp-vanilla-plus")
                ? ModConfig.get().music.modTrackWeight : original;
    }
}
