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
        public static final TagKey<Item> RAW_FISH_FOODS = registerCommon("foods/raw_fish");
        public static final TagKey<Item> RAW_MEAT_FOODS = registerCommon("foods/raw_meat");
        public static final TagKey<Item> FISHES = register("fishes");
        public static final TagKey<Item> FISHING_BAIT = register("fishing_bait");

        private static TagKey<Item> register(String name) {
            return TagKey.create(Registries.ITEM, SeaLife.id(name));
        }

        private static TagKey<Item> registerCommon(String name) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", name));
        }
    }

    public static class Biomes {
        public static final TagKey<Biome> IS_COLD = registerCommon("is_cold");
        public static final TagKey<Biome> IS_HOT = registerCommon("is_hot");
        public static final TagKey<Biome> IS_SNOWY = registerCommon("is_snowy");
        public static final TagKey<Biome> IS_WET = registerCommon("is_wet");
        public static final TagKey<Biome> IS_PLAINS = registerCommon("is_plains");
        public static final TagKey<Biome> IS_SNOWY_PLAINS = registerCommon("is_snowy_plains");
        public static final TagKey<Biome> IS_SWAMP = registerCommon("is_swamp");
        public static final TagKey<Biome> SPAWNS_ANCHOVY = register("spawns_anchovy");
        public static final TagKey<Biome> SPAWNS_ANGELFISH = register("spawns_angelfish");
        public static final TagKey<Biome> SPAWNS_ANGLERFISH = register("spawns_anglerfish");
        public static final TagKey<Biome> SPAWNS_BASS = register("spawns_bass");
        public static final TagKey<Biome> SPAWNS_BLUE_TANG = register("spawns_blue_tang");
        public static final TagKey<Biome> SPAWNS_BOWFIN = register("spawns_bowfin");
        public static final TagKey<Biome> SPAWNS_BUTTERFLYFISH = register("spawns_butterflyfish");
        public static final TagKey<Biome> SPAWNS_CARP = register("spawns_carp");
        public static final TagKey<Biome> SPAWNS_CATFISH = register("spawns_catfish");
        public static final TagKey<Biome> SPAWNS_CHUB = register("spawns_chub");
        public static final TagKey<Biome> SPAWNS_DAMSELFISH = register("spawns_damselfish");
        public static final TagKey<Biome> SPAWNS_ELECTRIC_RAY = register("spawns_electric_ray");
        public static final TagKey<Biome> SPAWNS_GOLDFISH = register("spawns_goldfish");
        public static final TagKey<Biome> SPAWNS_KOI = register("spawns_koi");
        public static final TagKey<Biome> SPAWNS_LAMPREY = register("spawns_lamprey");
        public static final TagKey<Biome> SPAWNS_LUNGFISH = register("spawns_lungfish");
        public static final TagKey<Biome> SPAWNS_MANTA_RAY = register("spawns_manta_ray");
        public static final TagKey<Biome> SPAWNS_MINNOW = register("spawns_minnow");
        public static final TagKey<Biome> SPAWNS_NEON_TETRA = register("spawns_neon_tetra");
        public static final TagKey<Biome> SPAWNS_NORTHERN_PIKE = register("spawns_northern_pike");
        public static final TagKey<Biome> SPAWNS_PERCH = register("spawns_perch");
        public static final TagKey<Biome> SPAWNS_PICKEREL = register("spawns_pickerel");
        public static final TagKey<Biome> SPAWNS_PIRANHA = register("spawns_piranha");
        public static final TagKey<Biome> SPAWNS_PUPFISH = register("spawns_pupfish");
        public static final TagKey<Biome> SPAWNS_SARDINE = register("spawns_sardine");
        public static final TagKey<Biome> SPAWNS_SIAMESE_FIGHTING_FISH = register(
                "spawns_siamese_fighting_fish");
        public static final TagKey<Biome> SPAWNS_WHITEMARGIN_STARGAZER = register(
                "spawns_whitemargin_stargazer");
        public static final TagKey<Biome> SPAWNS_STINGRAY = register("spawns_stingray");
        public static final TagKey<Biome> SPAWNS_SILVER_STRIPE_BLAASOP = register(
                "spawns_silver_stripe_blaasop");
        public static final TagKey<Biome> SPAWNS_TROUT = register("spawns_trout");
        public static final TagKey<Biome> SPAWNS_TUNA = register("spawns_tuna");
        public static final TagKey<Biome> SPAWNS_WALLEYE = register("spawns_walleye");

        private static TagKey<Biome> register(String name) {
            return TagKey.create(Registries.BIOME, SeaLife.id(name));
        }

        private static TagKey<Biome> registerCommon(String name) {
            return TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath("c", name));
        }
    }

    public static class EntityTypes {
        public static final TagKey<EntityType<?>> FISHES = register("fishes");
        public static final TagKey<EntityType<?>> COMMON_FISHES = register("common_fishes");
        public static final TagKey<EntityType<?>> UNCOMMON_FISHES = register("uncommon_fishes");
        public static final TagKey<EntityType<?>> RARE_FISHES = register("rare_fishes");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, SeaLife.id(name));
        }
    }
}
