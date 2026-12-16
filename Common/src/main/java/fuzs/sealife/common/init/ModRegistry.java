package fuzs.sealife.common.init;

import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import fuzs.sealife.common.SeaLife;

public class ModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(SeaLife.MOD_ID);

    public static void bootstrap() {
        ModBlocks.bootstrap();
        ModBlockEntityTypes.bootstrap();
        ModEntityTypes.bootstrap();
        ModItems.bootstrap();
        ModParticleTypes.bootstrap();
        ModContextKeySets.bootstrap();
        ModCreativeModeTabs.bootstrap();
    }
}
