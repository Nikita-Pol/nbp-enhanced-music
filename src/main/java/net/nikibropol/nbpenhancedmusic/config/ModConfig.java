package net.nikibropol.nbpenhancedmusic.config;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

@Config(name = "nbp-enhanced-music")
public class ModConfig implements ConfigData {

    @ConfigEntry.Category("music")
    @ConfigEntry.Gui.TransitiveObject
    public MusicSettings music = new MusicSettings();

    public static class MusicSettings {
        public boolean modMusicInVanillaBiomes = true;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 1, max = 50)
        public int modTrackWeight = 2;
        public boolean paleGardenMusic = true;
        public boolean stopMusicOnPaleGardenEnter = true;
    }

    public static ModConfig get() {
        return AutoConfig.getConfigHolder(ModConfig.class).getConfig();
    }
}
