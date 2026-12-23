package net.nikibropol.nbpenhancedmusic;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.ClientModInitializer;
import net.nikibropol.nbpenhancedmusic.client.PaleGardenMusicHandler;
import net.nikibropol.nbpenhancedmusic.config.ModConfig;

public class NBPEnhancedMusicClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        AutoConfig.register(ModConfig.class, GsonConfigSerializer::new);
        PaleGardenMusicHandler.register();
    }
}
