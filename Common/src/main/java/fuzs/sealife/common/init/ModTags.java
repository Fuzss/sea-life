package fuzs.sealife.common.init;

import fuzs.sealife.common.SeaLife;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> RAW_FISH_FOODS_ITEM_TAG = registerCommon("foods/raw_fish");
        public static final TagKey<Item> RAW_MEAT_FOODS_ITEM_TAG = registerCommon("foods/raw_meat");
        public static final TagKey<Item> FISHES_ITEM_TAG = register("fishes");
        public static final TagKey<Item> FISHING_BAIT_ITEM_TAG = register("fishing_bait");

        private static TagKey<Item> register(String name) {
            return TagKey.create(Registries.ITEM, SeaLife.id(name));
        }

        private static TagKey<Item> registerCommon(String name) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", name));
        }
    }

    public static class Biomes {
        public static final TagKey<Biome> IS_COLD_BIOME_TAG = registerCommon("is_cold");
        public static final TagKey<Biome> IS_HOT_BIOME_TAG = registerCommon("is_hot");
        public static final TagKey<Biome> IS_SNOWY_BIOME_TAG = registerCommon("is_snowy");
        public static final TagKey<Biome> IS_WET_BIOME_TAG = registerCommon("is_wet");
        public static final TagKey<Biome> IS_PLAINS_BIOME_TAG = registerCommon("is_plains");
        public static final TagKey<Biome> IS_SNOWY_PLAINS_BIOME_TAG = registerCommon("is_snowy_plains");
        public static final TagKey<Biome> IS_SWAMP_BIOME_TAG = registerCommon("is_swamp");
        public static final TagKey<Biome> SPAWNS_ANCHOVY_BIOME_TAG = register("spawns_anchovy");
        public static final TagKey<Biome> SPAWNS_ANGELFISH_BIOME_TAG = register("spawns_angelfish");
        public static final TagKey<Biome> SPAWNS_ANGLERFISH_BIOME_TAG = register("spawns_anglerfish");
        public static final TagKey<Biome> SPAWNS_BASS_BIOME_TAG = register("spawns_bass");
        public static final TagKey<Biome> SPAWNS_BLUE_TANG_BIOME_TAG = register("spawns_blue_tang");
        public static final TagKey<Biome> SPAWNS_BOWFIN_BIOME_TAG = register("spawns_bowfin");
        public static final TagKey<Biome> SPAWNS_BUTTERFLYFISH_BIOME_TAG = register("spawns_butterflyfish");
        public static final TagKey<Biome> SPAWNS_CARP_BIOME_TAG = register("spawns_carp");
        public static final TagKey<Biome> SPAWNS_CATFISH_BIOME_TAG = register("spawns_catfish");
        public static final TagKey<Biome> SPAWNS_CHUB_BIOME_TAG = register("spawns_chub");
        public static final TagKey<Biome> SPAWNS_DAMSELFISH_BIOME_TAG = register("spawns_damselfish");
        public static final TagKey<Biome> SPAWNS_ELECTRIC_RAY_BIOME_TAG = register("spawns_electric_ray");
        public static final TagKey<Biome> SPAWNS_GOLDFISH_BIOME_TAG = register("spawns_goldfish");
        public static final TagKey<Biome> SPAWNS_KOI_BIOME_TAG = register("spawns_koi");
        public static final TagKey<Biome> SPAWNS_LAMPREY_BIOME_TAG = register("spawns_lamprey");
        public static final TagKey<Biome> SPAWNS_LUNGFISH_BIOME_TAG = register("spawns_lungfish");
        public static final TagKey<Biome> SPAWNS_MANTA_RAY_BIOME_TAG = register("spawns_manta_ray");
        public static final TagKey<Biome> SPAWNS_MINNOW_BIOME_TAG = register("spawns_minnow");
        public static final TagKey<Biome> SPAWNS_NEON_TETRA_BIOME_TAG = register("spawns_neon_tetra");
        public static final TagKey<Biome> SPAWNS_NORTHERN_PIKE_BIOME_TAG = register("spawns_northern_pike");
        public static final TagKey<Biome> SPAWNS_PERCH_BIOME_TAG = register("spawns_perch");
        public static final TagKey<Biome> SPAWNS_PICKEREL_BIOME_TAG = register("spawns_pickerel");
        public static final TagKey<Biome> SPAWNS_PIRANHA_BIOME_TAG = register("spawns_piranha");
        public static final TagKey<Biome> SPAWNS_PUPFISH_BIOME_TAG = register("spawns_pupfish");
        public static final TagKey<Biome> SPAWNS_SARDINE_BIOME_TAG = register("spawns_sardine");
        public static final TagKey<Biome> SPAWNS_SIAMESE_FIGHTING_FISH_BIOME_TAG = register(
                "spawns_siamese_fighting_fish");
        public static final TagKey<Biome> SPAWNS_WHITEMARGIN_STARGAZER_BIOME_TAG = register(
                "spawns_whitemargin_stargazer");
        public static final TagKey<Biome> SPAWNS_STINGRAY_BIOME_TAG = register("spawns_stingray");
        public static final TagKey<Biome> SPAWNS_SILVER_STRIPE_BLAASOP_BIOME_TAG = register(
                "spawns_silver_stripe_blaasop");
        public static final TagKey<Biome> SPAWNS_TROUT_BIOME_TAG = register("spawns_trout");
        public static final TagKey<Biome> SPAWNS_TUNA_BIOME_TAG = register("spawns_tuna");
        public static final TagKey<Biome> SPAWNS_WALLEYE_BIOME_TAG = register("spawns_walleye");

        private static TagKey<Biome> register(String name) {
            return TagKey.create(Registries.BIOME, SeaLife.id(name));
        }

        private static TagKey<Biome> registerCommon(String name) {
            return TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("c", name));
        }
    }

    public static class EntityTypes {
        public static final TagKey<EntityType<?>> FISHES_ENTITY_TYPE_TAG = register("fishes");
        public static final TagKey<EntityType<?>> COMMON_FISHES_ENTITY_TYPE_TAG = register("common_fishes");
        public static final TagKey<EntityType<?>> UNCOMMON_FISHES_ENTITY_TYPE_TAG = register("uncommon_fishes");
        public static final TagKey<EntityType<?>> RARE_FISHES_ENTITY_TYPE_TAG = register("rare_fishes");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, SeaLife.id(name));
        }
    }
}
