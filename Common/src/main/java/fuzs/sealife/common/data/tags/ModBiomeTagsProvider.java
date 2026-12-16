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
        this.tag(ModTags.Biomes.SPAWNS_ANCHOVY)
                .add(Biomes.FROZEN_OCEAN,
                        Biomes.DEEP_FROZEN_OCEAN,
                        Biomes.COLD_OCEAN,
                        Biomes.DEEP_COLD_OCEAN,
                        Biomes.OCEAN,
                        Biomes.DEEP_OCEAN);

        // ANGELFISH - Tropical freshwater fish primarily in jungle rivers
        this.tag(ModTags.Biomes.SPAWNS_ANGELFISH)
                .addTag(BiomeTags.IS_JUNGLE)
                .addTag(ModTags.Biomes.IS_SWAMP);

        // ANGLERFISH - Deep sea fish from cold ocean depths
        this.tag(ModTags.Biomes.SPAWNS_ANGLERFISH)
                .add(Biomes.DEEP_FROZEN_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.DEEP_OCEAN);

        // BASS - Temperate freshwater fish, found in various water bodies
        this.tag(ModTags.Biomes.SPAWNS_BASS)
                .add(Biomes.RIVER, Biomes.MEADOW)
                .addTag(ModTags.Biomes.IS_PLAINS)
                .addTag(ModTags.Biomes.IS_SWAMP)
                .addTag(BiomeTags.IS_FOREST);

        // BLUE TANG - Tropical reef fish, warm ocean waters
        this.tag(ModTags.Biomes.SPAWNS_BLUE_TANG)
                .add(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN);

        // BOWFIN - Freshwater fish found in swamps and slow-moving rivers
        this.tag(ModTags.Biomes.SPAWNS_BOWFIN).add(Biomes.RIVER).addTag(ModTags.Biomes.IS_SWAMP);

        // BUTTERFLYFISH - Tropical reef fish in warm oceans
        this.tag(ModTags.Biomes.SPAWNS_BUTTERFLYFISH)
                .add(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN);

        // CARP - Freshwater fish, adaptable to many freshwater habitats
        this.tag(ModTags.Biomes.SPAWNS_CARP)
                .add(Biomes.RIVER)
                .addTag(ModTags.Biomes.IS_SWAMP)
                .addTag(ModTags.Biomes.IS_PLAINS)
                .addTag(BiomeTags.IS_FOREST);

        // CATFISH - Freshwater bottom-dwellers in various water bodies
        this.tag(ModTags.Biomes.SPAWNS_CATFISH).add(Biomes.RIVER).addTag(ModTags.Biomes.IS_SWAMP);

        // CHUB - Freshwater fish found in rivers and streams
        this.tag(ModTags.Biomes.SPAWNS_CHUB).add(Biomes.RIVER, Biomes.MEADOW).addTag(BiomeTags.IS_FOREST);

        // DAMSELFISH - Bright tropical reef fish
        this.tag(ModTags.Biomes.SPAWNS_DAMSELFISH)
                .add(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN);

        // ELECTRIC RAY - Saltwater fish found in various ocean depths
        this.tag(ModTags.Biomes.SPAWNS_ELECTRIC_RAY)
                .add(Biomes.OCEAN,
                        Biomes.DEEP_OCEAN,
                        Biomes.LUKEWARM_OCEAN,
                        Biomes.DEEP_LUKEWARM_OCEAN,
                        Biomes.WARM_OCEAN);

        // GOLDFISH - Domesticated freshwater fish
        this.tag(ModTags.Biomes.SPAWNS_GOLDFISH)
                .add(Biomes.RIVER, Biomes.MEADOW)
                .addTag(ModTags.Biomes.IS_PLAINS)
                .addTag(BiomeTags.IS_FOREST);

        // KOI - Ornamental variety of carp
        this.tag(ModTags.Biomes.SPAWNS_KOI)
                .add(Biomes.RIVER, Biomes.MEADOW, Biomes.CHERRY_GROVE)
                .addTag(ModTags.Biomes.IS_PLAINS)
                .addTag(BiomeTags.IS_FOREST);

        // LAMPREY - Parasitic fish found in both fresh and saltwater
        this.tag(ModTags.Biomes.SPAWNS_LAMPREY)
                .add(Biomes.RIVER, Biomes.OCEAN, Biomes.DEEP_OCEAN, Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN);

        // LUNGFISH - Freshwater fish that can breathe air, tropical regions
        this.tag(ModTags.Biomes.SPAWNS_LUNGFISH)
                .addTag(ModTags.Biomes.IS_SWAMP)
                .addTag(BiomeTags.IS_JUNGLE);

        // MANTA RAY - Large ocean dwellers, warm to temperate waters
        this.tag(ModTags.Biomes.SPAWNS_MANTA_RAY)
                .add(Biomes.OCEAN,
                        Biomes.DEEP_OCEAN,
                        Biomes.LUKEWARM_OCEAN,
                        Biomes.DEEP_LUKEWARM_OCEAN,
                        Biomes.WARM_OCEAN);

        // MINNOW - Small freshwater fish found in various habitats
        this.tag(ModTags.Biomes.SPAWNS_MINNOW)
                .add(Biomes.RIVER, Biomes.MEADOW)
                .addTag(ModTags.Biomes.IS_PLAINS)
                .addTag(BiomeTags.IS_FOREST);

        // NEON TETRA - Tropical freshwater fish, Amazon basin
        this.tag(ModTags.Biomes.SPAWNS_NEON_TETRA)
                .addTag(BiomeTags.IS_JUNGLE)
                .addTag(ModTags.Biomes.IS_SWAMP);

        // NORTHERN PIKE - Freshwater predator from cold regions
        this.tag(ModTags.Biomes.SPAWNS_NORTHERN_PIKE)
                .add(Biomes.FROZEN_RIVER, Biomes.GROVE)
                .addTag(ModTags.Biomes.IS_SNOWY_PLAINS)
                .addTag(BiomeTags.IS_TAIGA);

        // PERCH - Freshwater fish in lakes and rivers
        this.tag(ModTags.Biomes.SPAWNS_PERCH)
                .add(Biomes.RIVER, Biomes.MEADOW)
                .addTag(ModTags.Biomes.IS_PLAINS)
                .addTag(BiomeTags.IS_FOREST);

        // PICKEREL - Freshwater fish related to pike
        this.tag(ModTags.Biomes.SPAWNS_PICKEREL)
                .add(Biomes.RIVER, Biomes.MEADOW)
                .addTag(ModTags.Biomes.IS_SWAMP)
                .addTag(BiomeTags.IS_FOREST);

        // PIRANHA - Tropical freshwater predator
        this.tag(ModTags.Biomes.SPAWNS_PIRANHA)
                .addTag(BiomeTags.IS_JUNGLE)
                .addTag(ModTags.Biomes.IS_SWAMP);

        // PUPFISH - Small freshwater fish found in isolated waters
        this.tag(ModTags.Biomes.SPAWNS_PUPFISH)
                .add(Biomes.RIVER, Biomes.DESERT, Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU);

        // SARDINE - Saltwater fish that form large schools
        this.tag(ModTags.Biomes.SPAWNS_SARDINE)
                .add(Biomes.OCEAN, Biomes.DEEP_OCEAN, Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN);

        // SIAMESE FIGHTING FISH - Tropical freshwater fish
        this.tag(ModTags.Biomes.SPAWNS_SIAMESE_FIGHTING_FISH)
                .addTag(ModTags.Biomes.IS_SWAMP)
                .addTag(BiomeTags.IS_JUNGLE);

        // SILVER STRIPE BLAASOP - Cold water pufferfish
        this.tag(ModTags.Biomes.SPAWNS_SILVER_STRIPE_BLAASOP)
                .add(Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN, Biomes.FROZEN_OCEAN, Biomes.DEEP_FROZEN_OCEAN);

        // WHITEMARGIN STARGAZER - Tropical marine fish that buries in sand
        this.tag(ModTags.Biomes.SPAWNS_WHITEMARGIN_STARGAZER)
                .add(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN);

        // STINGRAY - Found in tropical to temperate coastal waters
        this.tag(ModTags.Biomes.SPAWNS_STINGRAY)
                .add(Biomes.OCEAN,
                        Biomes.DEEP_OCEAN,
                        Biomes.LUKEWARM_OCEAN,
                        Biomes.DEEP_LUKEWARM_OCEAN,
                        Biomes.WARM_OCEAN);

        // TROUT - Freshwater fish, cold-water streams and lakes
        this.tag(ModTags.Biomes.SPAWNS_TROUT).add(Biomes.GROVE).addTag(BiomeTags.IS_TAIGA, BiomeTags.IS_RIVER);

        // TUNA - Large open-ocean predators
        this.tag(ModTags.Biomes.SPAWNS_TUNA)
                .add(Biomes.OCEAN,
                        Biomes.DEEP_OCEAN,
                        Biomes.LUKEWARM_OCEAN,
                        Biomes.DEEP_LUKEWARM_OCEAN,
                        Biomes.WARM_OCEAN);

        // WALLEYE - Freshwater fish, northern lakes and rivers
        this.tag(ModTags.Biomes.SPAWNS_WALLEYE).add(Biomes.RIVER, Biomes.MEADOW).addTag(BiomeTags.IS_TAIGA);
    }
}
