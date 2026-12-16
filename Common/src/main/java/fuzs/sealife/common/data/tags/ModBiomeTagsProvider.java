package fuzs.sealife.common.data.tags;

import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import fuzs.sealife.common.init.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;

public class ModBiomeTagsProvider extends AbstractTagsProvider<Biome> {

    public ModBiomeTagsProvider(DataProviderContext context) {
        super(Registries.BIOME, context);
    }

    @Override
    public void addTags(HolderLookup.Provider registries) {

        // ANCHOVY - Saltwater fish found in cooler coastal waters
        this.tag(ModTags.Biomes.SPAWNS_ANCHOVY_BIOME_TAG)
                .add(Biomes.FROZEN_OCEAN,
                        Biomes.DEEP_FROZEN_OCEAN,
                        Biomes.COLD_OCEAN,
                        Biomes.DEEP_COLD_OCEAN,
                        Biomes.OCEAN,
                        Biomes.DEEP_OCEAN);

        // ANGELFISH - Tropical freshwater fish primarily in jungle rivers
        this.tag(ModTags.Biomes.SPAWNS_ANGELFISH_BIOME_TAG)
                .addTag(BiomeTags.IS_JUNGLE)
                .addTag(ModTags.Biomes.IS_SWAMP_BIOME_TAG);

        // ANGLERFISH - Deep sea fish from cold ocean depths
        this.tag(ModTags.Biomes.SPAWNS_ANGLERFISH_BIOME_TAG)
                .add(Biomes.DEEP_FROZEN_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.DEEP_OCEAN);

        // BASS - Temperate freshwater fish, found in various water bodies
        this.tag(ModTags.Biomes.SPAWNS_BASS_BIOME_TAG)
                .add(Biomes.RIVER, Biomes.MEADOW)
                .addTag(ModTags.Biomes.IS_PLAINS_BIOME_TAG)
                .addTag(ModTags.Biomes.IS_SWAMP_BIOME_TAG)
                .addTag(BiomeTags.IS_FOREST);

        // BLUE TANG - Tropical reef fish, warm ocean waters
        this.tag(ModTags.Biomes.SPAWNS_BLUE_TANG_BIOME_TAG)
                .add(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN);

        // BOWFIN - Freshwater fish found in swamps and slow-moving rivers
        this.tag(ModTags.Biomes.SPAWNS_BOWFIN_BIOME_TAG).add(Biomes.RIVER).addTag(ModTags.Biomes.IS_SWAMP_BIOME_TAG);

        // BUTTERFLYFISH - Tropical reef fish in warm oceans
        this.tag(ModTags.Biomes.SPAWNS_BUTTERFLYFISH_BIOME_TAG)
                .add(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN);

        // CARP - Freshwater fish, adaptable to many freshwater habitats
        this.tag(ModTags.Biomes.SPAWNS_CARP_BIOME_TAG)
                .add(Biomes.RIVER)
                .addTag(ModTags.Biomes.IS_SWAMP_BIOME_TAG)
                .addTag(ModTags.Biomes.IS_PLAINS_BIOME_TAG)
                .addTag(BiomeTags.IS_FOREST);

        // CATFISH - Freshwater bottom-dwellers in various water bodies
        this.tag(ModTags.Biomes.SPAWNS_CATFISH_BIOME_TAG).add(Biomes.RIVER).addTag(ModTags.Biomes.IS_SWAMP_BIOME_TAG);

        // CHUB - Freshwater fish found in rivers and streams
        this.tag(ModTags.Biomes.SPAWNS_CHUB_BIOME_TAG).add(Biomes.RIVER, Biomes.MEADOW).addTag(BiomeTags.IS_FOREST);

        // DAMSELFISH - Bright tropical reef fish
        this.tag(ModTags.Biomes.SPAWNS_DAMSELFISH_BIOME_TAG)
                .add(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN);

        // ELECTRIC RAY - Saltwater fish found in various ocean depths
        this.tag(ModTags.Biomes.SPAWNS_ELECTRIC_RAY_BIOME_TAG)
                .add(Biomes.OCEAN,
                        Biomes.DEEP_OCEAN,
                        Biomes.LUKEWARM_OCEAN,
                        Biomes.DEEP_LUKEWARM_OCEAN,
                        Biomes.WARM_OCEAN);

        // GOLDFISH - Domesticated freshwater fish
        this.tag(ModTags.Biomes.SPAWNS_GOLDFISH_BIOME_TAG)
                .add(Biomes.RIVER, Biomes.MEADOW)
                .addTag(ModTags.Biomes.IS_PLAINS_BIOME_TAG)
                .addTag(BiomeTags.IS_FOREST);

        // KOI - Ornamental variety of carp
        this.tag(ModTags.Biomes.SPAWNS_KOI_BIOME_TAG)
                .add(Biomes.RIVER, Biomes.MEADOW, Biomes.CHERRY_GROVE)
                .addTag(ModTags.Biomes.IS_PLAINS_BIOME_TAG)
                .addTag(BiomeTags.IS_FOREST);

        // LAMPREY - Parasitic fish found in both fresh and saltwater
        this.tag(ModTags.Biomes.SPAWNS_LAMPREY_BIOME_TAG)
                .add(Biomes.RIVER, Biomes.OCEAN, Biomes.DEEP_OCEAN, Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN);

        // LUNGFISH - Freshwater fish that can breathe air, tropical regions
        this.tag(ModTags.Biomes.SPAWNS_LUNGFISH_BIOME_TAG)
                .addTag(ModTags.Biomes.IS_SWAMP_BIOME_TAG)
                .addTag(BiomeTags.IS_JUNGLE);

        // MANTA RAY - Large ocean dwellers, warm to temperate waters
        this.tag(ModTags.Biomes.SPAWNS_MANTA_RAY_BIOME_TAG)
                .add(Biomes.OCEAN,
                        Biomes.DEEP_OCEAN,
                        Biomes.LUKEWARM_OCEAN,
                        Biomes.DEEP_LUKEWARM_OCEAN,
                        Biomes.WARM_OCEAN);

        // MINNOW - Small freshwater fish found in various habitats
        this.tag(ModTags.Biomes.SPAWNS_MINNOW_BIOME_TAG)
                .add(Biomes.RIVER, Biomes.MEADOW)
                .addTag(ModTags.Biomes.IS_PLAINS_BIOME_TAG)
                .addTag(BiomeTags.IS_FOREST);

        // NEON TETRA - Tropical freshwater fish, Amazon basin
        this.tag(ModTags.Biomes.SPAWNS_NEON_TETRA_BIOME_TAG)
                .addTag(BiomeTags.IS_JUNGLE)
                .addTag(ModTags.Biomes.IS_SWAMP_BIOME_TAG);

        // NORTHERN PIKE - Freshwater predator from cold regions
        this.tag(ModTags.Biomes.SPAWNS_NORTHERN_PIKE_BIOME_TAG)
                .add(Biomes.FROZEN_RIVER, Biomes.GROVE)
                .addTag(ModTags.Biomes.IS_SNOWY_PLAINS_BIOME_TAG)
                .addTag(BiomeTags.IS_TAIGA);

        // PERCH - Freshwater fish in lakes and rivers
        this.tag(ModTags.Biomes.SPAWNS_PERCH_BIOME_TAG)
                .add(Biomes.RIVER, Biomes.MEADOW)
                .addTag(ModTags.Biomes.IS_PLAINS_BIOME_TAG)
                .addTag(BiomeTags.IS_FOREST);

        // PICKEREL - Freshwater fish related to pike
        this.tag(ModTags.Biomes.SPAWNS_PICKEREL_BIOME_TAG)
                .add(Biomes.RIVER, Biomes.MEADOW)
                .addTag(ModTags.Biomes.IS_SWAMP_BIOME_TAG)
                .addTag(BiomeTags.IS_FOREST);

        // PIRANHA - Tropical freshwater predator
        this.tag(ModTags.Biomes.SPAWNS_PIRANHA_BIOME_TAG)
                .addTag(BiomeTags.IS_JUNGLE)
                .addTag(ModTags.Biomes.IS_SWAMP_BIOME_TAG);

        // PUPFISH - Small freshwater fish found in isolated waters
        this.tag(ModTags.Biomes.SPAWNS_PUPFISH_BIOME_TAG)
                .add(Biomes.RIVER, Biomes.DESERT, Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU);

        // SARDINE - Saltwater fish that form large schools
        this.tag(ModTags.Biomes.SPAWNS_SARDINE_BIOME_TAG)
                .add(Biomes.OCEAN, Biomes.DEEP_OCEAN, Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN);

        // SIAMESE FIGHTING FISH - Tropical freshwater fish
        this.tag(ModTags.Biomes.SPAWNS_SIAMESE_FIGHTING_FISH_BIOME_TAG)
                .addTag(ModTags.Biomes.IS_SWAMP_BIOME_TAG)
                .addTag(BiomeTags.IS_JUNGLE);

        // SILVER STRIPE BLAASOP - Cold water pufferfish
        this.tag(ModTags.Biomes.SPAWNS_SILVER_STRIPE_BLAASOP_BIOME_TAG)
                .add(Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.FROZEN_OCEAN, Biomes.DEEP_FROZEN_OCEAN);

        // WHITEMARGIN STARGAZER - Tropical marine fish that buries in sand
        this.tag(ModTags.Biomes.SPAWNS_WHITEMARGIN_STARGAZER_BIOME_TAG)
                .add(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN);

        // STINGRAY - Found in tropical to temperate coastal waters
        this.tag(ModTags.Biomes.SPAWNS_STINGRAY_BIOME_TAG)
                .add(Biomes.OCEAN,
                        Biomes.DEEP_OCEAN,
                        Biomes.LUKEWARM_OCEAN,
                        Biomes.DEEP_LUKEWARM_OCEAN,
                        Biomes.WARM_OCEAN);

        // TROUT - Freshwater fish, cold-water streams and lakes
        this.tag(ModTags.Biomes.SPAWNS_TROUT_BIOME_TAG).add(Biomes.GROVE).addTag(BiomeTags.IS_TAIGA, BiomeTags.IS_RIVER);

        // TUNA - Large open-ocean predators
        this.tag(ModTags.Biomes.SPAWNS_TUNA_BIOME_TAG)
                .add(Biomes.OCEAN,
                        Biomes.DEEP_OCEAN,
                        Biomes.LUKEWARM_OCEAN,
                        Biomes.DEEP_LUKEWARM_OCEAN,
                        Biomes.WARM_OCEAN);

        // WALLEYE - Freshwater fish, northern lakes and rivers
        this.tag(ModTags.Biomes.SPAWNS_WALLEYE_BIOME_TAG).add(Biomes.RIVER, Biomes.MEADOW).addTag(BiomeTags.IS_TAIGA);
    }
}
