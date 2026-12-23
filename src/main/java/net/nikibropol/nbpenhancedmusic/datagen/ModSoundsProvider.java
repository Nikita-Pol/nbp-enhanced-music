package net.nikibropol.nbpenhancedmusic.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricSoundsProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.nikibropol.nbpenhancedmusic.NBPEnhancedMusic;
import net.nikibropol.nbpenhancedmusic.sound.ModAmbientSounds;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModSoundsProvider extends FabricSoundsProvider {

    public ModSoundsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registryLookup, SoundExporter exporter) {
        ModAmbientSounds.playlists().forEach(playlist ->
                playlist(exporter, playlist.event(), playlist.vanilla(), playlist.files().toArray(String[]::new)));
    }

    private static void playlist(SoundExporter exporter, Holder<SoundEvent> event,
                                 List<String> vanillaEvents, String... files) {
        SoundTypeBuilder builder = SoundTypeBuilder.of(event.value())
                .subtitle(null);
        for (String file : files) {
            builder.sound(SoundTypeBuilder.RegistrationBuilder
                    .ofFile(Identifier.fromNamespaceAndPath(NBPEnhancedMusic.MOD_ID, file))
                    .stream(true)); // weight is in ModConfig
        }
        for (String vanilla : vanillaEvents) {
            builder.sound(SoundTypeBuilder.RegistrationBuilder
                    .ofEvent(SoundEvent.createVariableRangeEvent(Identifier.withDefaultNamespace(vanilla))));
        }
        exporter.add(event.value(), builder);
    }

    @Override
    public String getName() {
        return "NikiBroPol Enhanced Music Sounds";
    }
}
