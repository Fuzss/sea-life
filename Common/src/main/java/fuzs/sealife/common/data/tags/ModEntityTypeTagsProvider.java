package fuzs.sealife.common.data.tags;

import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import fuzs.sealife.common.init.ModEntityTypes;
import fuzs.sealife.common.init.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypeIds;

public class ModEntityTypeTagsProvider extends AbstractTagsProvider<EntityType<?>> {

    public ModEntityTypeTagsProvider(DataProviderContext context) {
        super(Registries.ENTITY_TYPE, context);
    }

    @Override
    public void addTags(HolderLookup.Provider registries) {
        this.tag(EntityTypeTags.AXOLOTL_HUNT_TARGETS).addTag(ModTags.EntityTypes.FISHES);
        this.tag(EntityTypeTags.CAN_BREATHE_UNDER_WATER).addTag(ModTags.EntityTypes.FISHES);
        this.tag(EntityTypeTags.AQUATIC).addTag(ModTags.EntityTypes.FISHES);
        this.tag(EntityTypeTags.NOT_SCARY_FOR_PUFFERFISH).addTag(ModTags.EntityTypes.FISHES);
        this.tag(ModTags.EntityTypes.FISHES)
                .addTag(ModTags.EntityTypes.COMMON_FISHES,
                        ModTags.EntityTypes.UNCOMMON_FISHES,
                        ModTags.EntityTypes.RARE_FISHES);
        this.tag(ModTags.EntityTypes.COMMON_FISHES)
                .add(EntityTypeIds.COD, EntityTypeIds.SALMON)
                .add(ModEntityTypes.ANCHOVY,
                        ModEntityTypes.BASS,
                        ModEntityTypes.CARP,
                        ModEntityTypes.CHUB,
                        ModEntityTypes.GOLDFISH,
                        ModEntityTypes.NEON_TETRA,
                        ModEntityTypes.PERCH,
                        ModEntityTypes.SARDINE,
                        ModEntityTypes.TROUT,
                        ModEntityTypes.WALLEYE)
                .addOptional("aquaculture:atlantic_herring",
                        "aquaculture:synodontis",
                        "aquaculture:bluegill",
                        "aquaculture:brown_shrooma",
                        "aquaculture:red_shrooma",
                        "aquaculture:perch");
        this.tag(ModTags.EntityTypes.UNCOMMON_FISHES)
                .add(EntityTypeIds.PUFFERFISH, EntityTypeIds.TROPICAL_FISH)
                .add(ModEntityTypes.ANGELFISH,
                        ModEntityTypes.BLUE_TANG,
                        ModEntityTypes.BOWFIN,
                        ModEntityTypes.BUTTERFLYFISH,
                        ModEntityTypes.CATFISH,
                        ModEntityTypes.DAMSELFISH,
                        ModEntityTypes.KOI,
                        ModEntityTypes.LAMPREY,
                        ModEntityTypes.NORTHERN_PIKE,
                        ModEntityTypes.PICKEREL,
                        ModEntityTypes.PUPFISH,
                        ModEntityTypes.SIAMESE_FIGHTING_FISH,
                        ModEntityTypes.WHITEMARGIN_STARGAZER,
                        ModEntityTypes.TUNA)
                .addOptional("aquaculture:blackfish",
                        "aquaculture:pollock",
                        "aquaculture:boulti",
                        "aquaculture:smallmouth_bass",
                        "aquaculture:brown_trout",
                        "aquaculture:carp",
                        "aquaculture:catfish",
                        "aquaculture:minnow",
                        "aquaculture:jellyfish");
        this.tag(ModTags.EntityTypes.RARE_FISHES)
                .add(ModEntityTypes.ANGLERFISH,
                        ModEntityTypes.ELECTRIC_RAY,
                        ModEntityTypes.LUNGFISH,
                        ModEntityTypes.MANTA_RAY,
                        ModEntityTypes.PIRANHA,
                        ModEntityTypes.SILVER_STRIPE_BLAASOP,
                        ModEntityTypes.STINGRAY)
                .addOptional("aquaculture:atlantic_cod",
                        "aquaculture:pacific_halibut",
                        "aquaculture:atlantic_halibut",
                        "aquaculture:pink_salmon",
                        "aquaculture:rainbow_trout",
                        "aquaculture:bayad",
                        "aquaculture:capitaine",
                        "aquaculture:gar",
                        "aquaculture:muskellunge",
                        "aquaculture:arapaima",
                        "aquaculture:piranha",
                        "aquaculture:tambaqui",
                        "aquaculture:red_grouper",
                        "aquaculture:tuna");
    }
}
