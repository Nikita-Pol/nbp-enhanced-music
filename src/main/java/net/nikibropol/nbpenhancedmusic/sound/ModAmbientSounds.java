package net.nikibropol.nbpenhancedmusic.sound;

import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.Musics;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.attribute.BackgroundMusic;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.nikibropol.nbpenhancedmusic.NBPEnhancedMusic;
import net.nikibropol.nbpenhancedmusic.config.ModConfig;

import java.util.*;

public class ModAmbientSounds {

    public record Playlist(Holder<SoundEvent> event, List<String> files, List<String> vanilla) {}

    private static final Map<ResourceKey<Biome>, List<String>> TRACKS = new LinkedHashMap<>();
    private static final Map<ResourceKey<Biome>, List<String>> VANILLA = new HashMap<>();
    private static final Set<ResourceKey<Biome>> NO_GAME_MUSIC = new HashSet<>();
    private static final Map<ResourceKey<Biome>, Holder<SoundEvent>> EVENTS = new LinkedHashMap<>();

    static {
        defineMusic();
        for (ResourceKey<Biome> biome : TRACKS.keySet()) {
            Identifier id = Identifier.fromNamespaceAndPath(NBPEnhancedMusic.MOD_ID, "music_" + biome.identifier().getPath());
            EVENTS.put(biome, Holder.direct(SoundEvent.createVariableRangeEvent(id)));
        }
    }

    public static BackgroundMusic music(Holder<Biome> biome, BackgroundMusic original) {
        Holder<SoundEvent> event = biome.unwrapKey().map(EVENTS::get).orElse(null);
        if (event == null || !isEnabled(biome)) return original;
        // keep vanilla underwater music
        return new BackgroundMusic(Optional.of(Musics.createGameMusic(event)), Optional.empty(), original.underwaterMusic());
    }

    public static float volume(Holder<Biome> biome, float original) {
        return biome.is(Biomes.PALE_GARDEN) && isEnabled(biome) ? 0.5F : original;
    }

    private static boolean isEnabled(Holder<Biome> biome) {
        ModConfig.MusicSettings config = ModConfig.get().music;
        return config.modMusicInVanillaBiomes && (config.paleGardenMusic || !biome.is(Biomes.PALE_GARDEN));
    }

    private static void defineMusic() {
        track("they_still_wait_you", Biomes.PLAINS, Biomes.SNOWY_PLAINS, Biomes.SUNFLOWER_PLAINS, Biomes.DEEP_DARK);
        track("what_are_you_waiting_for",
                Biomes.CHERRY_GROVE, Biomes.LUSH_CAVES, Biomes.BEACH, Biomes.SNOWY_BEACH, Biomes.RIVER,
                Biomes.OCEAN, Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.DEEP_FROZEN_OCEAN,
                Biomes.DEEP_LUKEWARM_OCEAN, Biomes.DEEP_OCEAN, Biomes.FROZEN_OCEAN,
                Biomes.LUKEWARM_OCEAN, Biomes.WARM_OCEAN, Biomes.MUSHROOM_FIELDS);
        track("it_feels_like_the_end_of_the_story", Biomes.THE_END,
                Biomes.END_BARRENS, Biomes.END_HIGHLANDS, Biomes.END_MIDLANDS, Biomes.SMALL_END_ISLANDS);
        track("time_to_break_the_ice", Biomes.SNOWY_BEACH, Biomes.SNOWY_TAIGA, Biomes.SNOWY_PLAINS, Biomes.SNOWY_SLOPES,
                Biomes.ICE_SPIKES, Biomes.FROZEN_OCEAN, Biomes.FROZEN_PEAKS, Biomes.FROZEN_RIVER, Biomes.DEEP_FROZEN_OCEAN, Biomes.ICE_CAVES);
        track("crystallized_caves_minecraft", Biomes.ICE_SPIKES, Biomes.FROZEN_PEAKS, Biomes.SNOWY_SLOPES,Biomes.SNOWY_BEACH,
                Biomes.FROZEN_OCEAN, Biomes.DEEP_FROZEN_OCEAN, Biomes.FROZEN_RIVER, Biomes.DRIPSTONE_CAVES, Biomes.ICE_CAVES);

        track("ambient_sleeping_forest",
                Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.DARK_FOREST, Biomes.FLOWER_FOREST, Biomes.WINDSWEPT_FOREST,
                Biomes.OLD_GROWTH_BIRCH_FOREST, Biomes.CHERRY_GROVE, Biomes.TAIGA, Biomes.OLD_GROWTH_PINE_TAIGA,
                Biomes.SWAMP, Biomes.OLD_GROWTH_SPRUCE_TAIGA, Biomes.SNOWY_TAIGA, Biomes.PALE_GARDEN, Biomes.JUNGLE,
                Biomes.BAMBOO_JUNGLE, Biomes.SPARSE_JUNGLE, Biomes.MANGROVE_SWAMP, Biomes.SAVANNA,
                Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA, Biomes.DAPPLED_FOREST);

        track("a_walk_around_the_lake", Biomes.PALE_GARDEN, Biomes.DEEP_DARK, Biomes.SWAMP, Biomes.MANGROVE_SWAMP);
        track("across_the_fog_and_silence", Biomes.PALE_GARDEN, Biomes.DEEP_DARK);
        track("the_traitor_is_still_among_us", Biomes.PALE_GARDEN, Biomes.DEEP_DARK, Biomes.DRIPSTONE_CAVES);
        track("they_know_where_you_are", Biomes.PALE_GARDEN, Biomes.DEEP_DARK);

        //=============================================================================================
        // Vanilla music recovery after set ModSounds (Check event name in SoundEvents.java)
        vanilla("music.overworld.deep_dark", Biomes.DEEP_DARK);
        vanilla("music.overworld.swamp", Biomes.SWAMP, Biomes.MANGROVE_SWAMP);
        vanilla("music.overworld.dripstone_caves", Biomes.DRIPSTONE_CAVES);
        vanilla("music.overworld.sulfur_caves", Biomes.ICE_CAVES);
        vanilla("music.overworld.lush_caves", Biomes.LUSH_CAVES);
        vanilla("music.overworld.cherry_grove", Biomes.CHERRY_GROVE);
        vanilla("music.overworld.forest", Biomes.FOREST, Biomes.BIRCH_FOREST, Biomes.OLD_GROWTH_BIRCH_FOREST, Biomes.DAPPLED_FOREST);
        vanilla("music.overworld.flower_forest", Biomes.FLOWER_FOREST);
        vanilla("music.overworld.jungle", Biomes.JUNGLE);
        vanilla("music.overworld.bamboo_jungle", Biomes.BAMBOO_JUNGLE);
        vanilla("music.overworld.sparse_jungle", Biomes.SPARSE_JUNGLE);
        vanilla("music.overworld.old_growth_taiga", Biomes.OLD_GROWTH_PINE_TAIGA, Biomes.OLD_GROWTH_SPRUCE_TAIGA);
        vanilla("music.overworld.frozen_peaks", Biomes.FROZEN_PEAKS);
        vanilla("music.overworld.snowy_slopes", Biomes.SNOWY_SLOPES);
        vanilla("music.end", Biomes.THE_END, Biomes.END_BARRENS, Biomes.END_HIGHLANDS,
                Biomes.END_MIDLANDS, Biomes.SMALL_END_ISLANDS);

        //=============================================================================================================
        // Without music.game
        noGameMusic(Biomes.PALE_GARDEN, Biomes.THE_END, Biomes.END_BARRENS, Biomes.END_HIGHLANDS,
                Biomes.END_MIDLANDS, Biomes.SMALL_END_ISLANDS);
    }


    public static List<Playlist> playlists() {
        List<Playlist> result = new ArrayList<>();
        EVENTS.forEach((biome, event) -> {
            List<String> vanilla = new ArrayList<>();
            if (!NO_GAME_MUSIC.contains(biome)) vanilla.add("music.game");
            vanilla.addAll(VANILLA.getOrDefault(biome, List.of()));
            result.add(new Playlist(event, TRACKS.get(biome), vanilla));
        });
        return result;
    }

    @SafeVarargs
    private static void track(String file, ResourceKey<Biome>... biomes) {
        for (ResourceKey<Biome> biome : biomes) {
            TRACKS.computeIfAbsent(biome, resourceKey -> new ArrayList<>()).add(file);
        }
    }

    @SafeVarargs
    private static void vanilla(String event, ResourceKey<Biome>... biomes) {
        for (ResourceKey<Biome> biome : biomes) {
            VANILLA.computeIfAbsent(biome, resourceKey -> new ArrayList<>()).add(event);
        }
    }

    @SafeVarargs
    private static void noGameMusic(ResourceKey<Biome>... biomes) {

        NO_GAME_MUSIC.addAll(Arrays.asList(biomes));
    }
}