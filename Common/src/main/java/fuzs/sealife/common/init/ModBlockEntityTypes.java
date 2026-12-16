package fuzs.sealife.common.init;

import fuzs.sealife.common.world.level.block.entity.FishTrapBlockEntity;
import fuzs.sealife.common.world.level.block.entity.HatcheryBlockEntity;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ModBlockEntityTypes {
    public static final Holder.Reference<BlockEntityType<FishTrapBlockEntity>> FISH_TRAP_BLOCK_ENTITY_TYPE = ModRegistry.REGISTRIES.registerBlockEntityType(
            "fish_trap",
            FishTrapBlockEntity::new,
            ModBlocks.FISH_TRAP);
    public static final Holder.Reference<BlockEntityType<HatcheryBlockEntity>> HATCHERY_BLOCK_ENTITY_TYPE = ModRegistry.REGISTRIES.registerBlockEntityType(
            "hatchery",
            HatcheryBlockEntity::new,
            ModBlocks.HATCHERY);

    public static void bootstrap() {
        // NO-OP
    }
}
