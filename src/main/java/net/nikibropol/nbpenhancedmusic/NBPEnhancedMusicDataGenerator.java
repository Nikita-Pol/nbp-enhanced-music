package net.nikibropol.nbpenhancedmusic;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.nikibropol.nbpenhancedmusic.datagen.ModSoundsProvider;

public class NBPEnhancedMusicDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        var pack = fabricDataGenerator.createPack();
        pack.addProvider(ModSoundsProvider::new);
    }
}
