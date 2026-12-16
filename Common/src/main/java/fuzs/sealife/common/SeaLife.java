package fuzs.sealife.common;

import fuzs.puzzleslib.common.api.biome.v2.BiomeLoadingPhase;
import fuzs.puzzleslib.common.api.biome.v2.BiomeTransformer;
import fuzs.puzzleslib.common.api.config.v3.ConfigHolder;
import fuzs.puzzleslib.common.api.core.v1.ModConstructor;
import fuzs.puzzleslib.common.api.core.v1.context.BiomeTransformationsContext;
import fuzs.puzzleslib.common.api.core.v1.context.EntityAttributesContext;
import fuzs.puzzleslib.common.api.core.v1.context.SpawnPlacementsContext;
import fuzs.puzzleslib.common.api.event.v1.server.LootTableLoadCallback;
import fuzs.sealife.common.config.CommonConfig;
import fuzs.sealife.common.config.ServerConfig;
import fuzs.sealife.common.init.ModEntityTypes;
import fuzs.sealife.common.init.ModLootTables;
import fuzs.sealife.common.init.ModRegistry;
import fuzs.sealife.common.init.ModTags;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.biome.Biome;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Supplier;

public class SeaLife implements ModConstructor {
    public static final String MOD_ID = "sealife";
    public static final String MOD_NAME = "Sea Life";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    public static final ConfigHolder CONFIG = ConfigHolder.builder(MOD_ID)
            .common(CommonConfig.class)
            .server(ServerConfig.class);

    @Override
    public void onConstructMod() {
        ModRegistry.bootstrap();
        registerEventHandlers();
    }

    private static void registerEventHandlers() {
        LootTableLoadCallback.EVENT.register(ModLootTables::onLootTableLoad);
    }

    @Override
    public void onRegisterEntityAttributes(EntityAttributesContext context) {
        ModEntityTypes.onRegisterEntityAttributes(context);
    }

    @Override
    public void onRegisterSpawnPlacements(SpawnPlacementsContext context) {
        ModEntityTypes.onRegisterSpawnPlacements(context);
    }

    @Override
    public void onRegisterBiomeTransformations(BiomeTransformationsContext context) {
        addFishSpawn(context,
                ModEntityTypes.ANCHOVY,
                ModTags.Biomes.SPAWNS_ANCHOVY,
                () -> CONFIG.get(CommonConfig.class).anchovy);
        addFishSpawn(context,
                ModEntityTypes.ANGELFISH,
                ModTags.Biomes.SPAWNS_ANGELFISH,
                () -> CONFIG.get(CommonConfig.class).angelfish);
        addFishSpawn(context,
                ModEntityTypes.ANGLERFISH,
                ModTags.Biomes.SPAWNS_ANGLERFISH,
                () -> CONFIG.get(CommonConfig.class).anglerfish);
        addFishSpawn(context,
                ModEntityTypes.BASS,
                ModTags.Biomes.SPAWNS_BASS,
                () -> CONFIG.get(CommonConfig.class).bass);
        addFishSpawn(context,
                ModEntityTypes.BLUE_TANG,
                ModTags.Biomes.SPAWNS_BLUE_TANG,
                () -> CONFIG.get(CommonConfig.class).blueTang);
        addFishSpawn(context,
                ModEntityTypes.BOWFIN,
                ModTags.Biomes.SPAWNS_BOWFIN,
                () -> CONFIG.get(CommonConfig.class).bowfin);
        addFishSpawn(context,
                ModEntityTypes.BUTTERFLYFISH,
                ModTags.Biomes.SPAWNS_BUTTERFLYFISH,
                () -> CONFIG.get(CommonConfig.class).butterflyfish);
        addFishSpawn(context,
                ModEntityTypes.CARP,
                ModTags.Biomes.SPAWNS_CARP,
                () -> CONFIG.get(CommonConfig.class).carp);
        addFishSpawn(context,
                ModEntityTypes.CATFISH,
                ModTags.Biomes.SPAWNS_CATFISH,
                () -> CONFIG.get(CommonConfig.class).catfish);
        addFishSpawn(context,
                ModEntityTypes.CHUB,
                ModTags.Biomes.SPAWNS_CHUB,
                () -> CONFIG.get(CommonConfig.class).chub);
        addFishSpawn(context,
                ModEntityTypes.DAMSELFISH,
                ModTags.Biomes.SPAWNS_DAMSELFISH,
                () -> CONFIG.get(CommonConfig.class).damselfish);
        addFishSpawn(context,
                ModEntityTypes.ELECTRIC_RAY,
                ModTags.Biomes.SPAWNS_ELECTRIC_RAY,
                () -> CONFIG.get(CommonConfig.class).electricRay);
        addFishSpawn(context,
                ModEntityTypes.GOLDFISH,
                ModTags.Biomes.SPAWNS_GOLDFISH,
                () -> CONFIG.get(CommonConfig.class).goldfish);
        addFishSpawn(context,
                ModEntityTypes.KOI,
                ModTags.Biomes.SPAWNS_KOI,
                () -> CONFIG.get(CommonConfig.class).koi);
        addFishSpawn(context,
                ModEntityTypes.LAMPREY,
                ModTags.Biomes.SPAWNS_LAMPREY,
                () -> CONFIG.get(CommonConfig.class).lamprey);
        addFishSpawn(context,
                ModEntityTypes.LUNGFISH,
                ModTags.Biomes.SPAWNS_LUNGFISH,
                () -> CONFIG.get(CommonConfig.class).lungfish);
        addFishSpawn(context,
                ModEntityTypes.MANTA_RAY,
                ModTags.Biomes.SPAWNS_MANTA_RAY,
                () -> CONFIG.get(CommonConfig.class).mantaRay);
        addFishSpawn(context,
                ModEntityTypes.MINNOW,
                ModTags.Biomes.SPAWNS_MINNOW,
                () -> CONFIG.get(CommonConfig.class).minnow);
        addFishSpawn(context,
                ModEntityTypes.NEON_TETRA,
                ModTags.Biomes.SPAWNS_NEON_TETRA,
                () -> CONFIG.get(CommonConfig.class).neonTetra);
        addFishSpawn(context,
                ModEntityTypes.NORTHERN_PIKE,
                ModTags.Biomes.SPAWNS_NORTHERN_PIKE,
                () -> CONFIG.get(CommonConfig.class).northernPike);
        addFishSpawn(context,
                ModEntityTypes.PERCH,
                ModTags.Biomes.SPAWNS_PERCH,
                () -> CONFIG.get(CommonConfig.class).perch);
        addFishSpawn(context,
                ModEntityTypes.PICKEREL,
                ModTags.Biomes.SPAWNS_PICKEREL,
                () -> CONFIG.get(CommonConfig.class).pickerel);
        addFishSpawn(context,
                ModEntityTypes.PIRANHA,
                ModTags.Biomes.SPAWNS_PIRANHA,
                () -> CONFIG.get(CommonConfig.class).piranha);
        addFishSpawn(context,
                ModEntityTypes.PUPFISH,
                ModTags.Biomes.SPAWNS_PUPFISH,
                () -> CONFIG.get(CommonConfig.class).pupfish);
        addFishSpawn(context,
                ModEntityTypes.SARDINE,
                ModTags.Biomes.SPAWNS_SARDINE,
                () -> CONFIG.get(CommonConfig.class).sardine);
        addFishSpawn(context,
                ModEntityTypes.SIAMESE_FIGHTING_FISH,
                ModTags.Biomes.SPAWNS_SIAMESE_FIGHTING_FISH,
                () -> CONFIG.get(CommonConfig.class).siameseFightingFish);
        addFishSpawn(context,
                ModEntityTypes.WHITEMARGIN_STARGAZER,
                ModTags.Biomes.SPAWNS_WHITEMARGIN_STARGAZER,
                () -> CONFIG.get(CommonConfig.class).whitemarginStargazer);
        addFishSpawn(context,
                ModEntityTypes.STINGRAY,
                ModTags.Biomes.SPAWNS_STINGRAY,
                () -> CONFIG.get(CommonConfig.class).stingray);
        addFishSpawn(context,
                ModEntityTypes.SILVER_STRIPE_BLAASOP,
                ModTags.Biomes.SPAWNS_SILVER_STRIPE_BLAASOP,
                () -> CONFIG.get(CommonConfig.class).silverStripeBlaasop);
        addFishSpawn(context,
                ModEntityTypes.TROUT,
                ModTags.Biomes.SPAWNS_TROUT,
                () -> CONFIG.get(CommonConfig.class).trout);
        addFishSpawn(context,
                ModEntityTypes.TUNA,
                ModTags.Biomes.SPAWNS_TUNA,
                () -> CONFIG.get(CommonConfig.class).tuna);
        addFishSpawn(context,
                ModEntityTypes.WALLEYE,
                ModTags.Biomes.SPAWNS_WALLEYE,
                () -> CONFIG.get(CommonConfig.class).walleye);
    }

    static void addFishSpawn(BiomeTransformationsContext context, Holder.Reference<? extends EntityType<?>> holder, TagKey<Biome> tagKey, Supplier<CommonConfig.FishSpawnConfig> configSupplier) {
        context.registerBiomeTransformation(BiomeLoadingPhase.ADD,
                (RegistryAccess registryAccess, Holder<Biome> biome) -> {
                    return biome.is(tagKey);
                },
                (RegistryAccess registryAccess, Holder<Biome> biome, BiomeTransformer.Context transformation) -> {
                    CommonConfig.FishSpawnConfig config = configSupplier.get();
                    transformation.mobSpawns()
                            .addSpawn(holder.value(), config.weight, UniformInt.of(config.minCount, config.maxCount));
                });
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
