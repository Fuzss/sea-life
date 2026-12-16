package fuzs.sealife.common.client;

import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v1.context.BuiltInClientContentContext;
import fuzs.puzzleslib.common.api.client.core.v1.context.LayerDefinitionsContext;
import fuzs.sealife.common.client.model.*;
import fuzs.sealife.common.client.model.geom.ModModelLayers;
import fuzs.sealife.common.client.particle.CustomBubbleParticle;
import fuzs.sealife.common.client.renderer.blockentity.FishTrapRenderer;
import fuzs.sealife.common.client.renderer.blockentity.HatcheryRenderer;
import fuzs.sealife.common.client.renderer.entity.FishRenderer;
import fuzs.sealife.common.init.ModBlockEntityTypes;
import fuzs.sealife.common.init.ModEntityTypes;
import fuzs.sealife.common.init.ModParticleTypes;
import net.minecraft.client.model.animal.fish.SalmonModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.fish.AbstractFish;

public class SeaLifeClient implements ClientModConstructor {

    @Override
    public void onRegisterBuiltInClientContent(BuiltInClientContentContext context) {
        context.registerBlockEntityRenderer(ModBlockEntityTypes.FISH_TRAP_BLOCK_ENTITY_TYPE, FishTrapRenderer::new);
        context.registerBlockEntityRenderer(ModBlockEntityTypes.HATCHERY_BLOCK_ENTITY_TYPE, HatcheryRenderer::new);
        registerEntityRenderer(context, ModEntityTypes.ANCHOVY, ModModelLayers.ANCHOVY);
        registerEntityRenderer(context, ModEntityTypes.ANGELFISH, ModModelLayers.ANGELFISH);
        registerEntityRenderer(context, ModEntityTypes.ANGLERFISH, ModModelLayers.ANGLERFISH);
        registerEntityRenderer(context, ModEntityTypes.BASS, ModModelLayers.BASS);
        registerEntityRenderer(context, ModEntityTypes.BLUE_TANG, ModModelLayers.BLUE_TANG);
        registerEntityRenderer(context, ModEntityTypes.BOWFIN, ModModelLayers.BOWFIN);
        registerEntityRenderer(context, ModEntityTypes.BUTTERFLYFISH, ModModelLayers.BUTTERFLYFISH);
        registerEntityRenderer(context, ModEntityTypes.CARP, ModModelLayers.CARP);
        registerEntityRenderer(context, ModEntityTypes.CATFISH, ModModelLayers.CATFISH);
        registerEntityRenderer(context, ModEntityTypes.CHUB, ModModelLayers.CHUB);
        registerEntityRenderer(context, ModEntityTypes.DAMSELFISH, ModModelLayers.DAMSELFISH);
        context.registerEntityRenderer(ModEntityTypes.ELECTRIC_RAY,
                (EntityRendererProvider.Context contextX) -> new FishRenderer(contextX,
                        ModModelLayers.ELECTRIC_RAY,
                        FishModel::new,
                        false));
        registerEntityRenderer(context, ModEntityTypes.GOLDFISH, ModModelLayers.GOLDFISH);
        registerEntityRenderer(context, ModEntityTypes.KOI, ModModelLayers.KOI);
        registerEntityRenderer(context, ModEntityTypes.LAMPREY, ModModelLayers.LAMPREY);
        registerEntityRenderer(context, ModEntityTypes.LUNGFISH, ModModelLayers.LUNGFISH);
        context.registerEntityRenderer(ModEntityTypes.MANTA_RAY,
                (EntityRendererProvider.Context contextX) -> new FishRenderer(contextX,
                        ModModelLayers.MANTA_RAY,
                        FishModel::new,
                        false));
        registerEntityRenderer(context, ModEntityTypes.MINNOW, ModModelLayers.MINNOW);
        registerEntityRenderer(context, ModEntityTypes.NEON_TETRA, ModModelLayers.NEON_TETRA);
        registerEntityRenderer(context, ModEntityTypes.NORTHERN_PIKE, ModModelLayers.NORTHERN_PIKE);
        registerEntityRenderer(context, ModEntityTypes.PERCH, ModModelLayers.PERCH);
        registerEntityRenderer(context, ModEntityTypes.PICKEREL, ModModelLayers.PICKEREL);
        registerEntityRenderer(context, ModEntityTypes.PIRANHA, ModModelLayers.PIRANHA);
        registerEntityRenderer(context, ModEntityTypes.PUPFISH, ModModelLayers.PUPFISH);
        registerEntityRenderer(context, ModEntityTypes.SARDINE, ModModelLayers.SARDINE);
        registerEntityRenderer(context,
                ModEntityTypes.SIAMESE_FIGHTING_FISH,
                ModModelLayers.SIAMESE_FIGHTING_FISH);
        registerEntityRenderer(context,
                ModEntityTypes.SILVER_STRIPE_BLAASOP,
                ModModelLayers.SILVER_STRIPE_BLAASOP);
        context.registerEntityRenderer(ModEntityTypes.STINGRAY,
                (EntityRendererProvider.Context contextX) -> new FishRenderer(contextX,
                        ModModelLayers.STINGRAY,
                        FishModel::new,
                        false));
        registerEntityRenderer(context, ModEntityTypes.TROUT, ModModelLayers.TROUT);
        registerEntityRenderer(context, ModEntityTypes.TUNA, ModModelLayers.TUNA);
        registerEntityRenderer(context, ModEntityTypes.WALLEYE, ModModelLayers.WALLEYE);
        registerEntityRenderer(context,
                ModEntityTypes.WHITEMARGIN_STARGAZER,
                ModModelLayers.WHITEMARGIN_STARGAZER);
        context.registerParticleProvider(ModParticleTypes.BUBBLE_PARTICLE_TYPE,
                CustomBubbleParticle.Provider::new);
    }

    private static <T extends AbstractFish> void registerEntityRenderer(BuiltInClientContentContext context, Holder<? extends EntityType<? extends T>> entityType, ModelLayerLocation modelLayerLocation) {
        context.registerEntityRenderer(entityType,
                (EntityRendererProvider.Context contextX) -> new FishRenderer(contextX,
                        modelLayerLocation,
                        FishModel::new));
    }

    @Override
    public void onRegisterLayerDefinitions(LayerDefinitionsContext context) {
        context.registerLayerDefinition(ModModelLayers.ANCHOVY, SmallFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.ANGELFISH, AngelfishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.ANGLERFISH, AnglerfishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.BASS, FatFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.BLUE_TANG, TallFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.BOWFIN, LongFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.BUTTERFLYFISH, AngelfishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.CARP, FatFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.CATFISH, LongFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.CHUB, SalmonModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.DAMSELFISH, TallFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.ELECTRIC_RAY, ElectricRayModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.GOLDFISH, SmallFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.KOI, FatFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.LAMPREY, LampreyModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.LUNGFISH, LongFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.MANTA_RAY, MantaRayModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.MINNOW, SmallFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.NEON_TETRA, SmallFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.NORTHERN_PIKE, PikeModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.PERCH, FatFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.PICKEREL, PikeModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.PIRANHA, FatFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.PUPFISH, SmallFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.SARDINE, SmallFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.SIAMESE_FIGHTING_FISH,
                SiameseFightingFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.SILVER_STRIPE_BLAASOP, SalmonModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.STINGRAY, StingRayModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.TROUT, SalmonModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.TUNA, FatFishModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.WALLEYE, SalmonModel::createBodyLayer);
        context.registerLayerDefinition(ModModelLayers.WHITEMARGIN_STARGAZER, StargazerModel::createBodyLayer);
    }
}
