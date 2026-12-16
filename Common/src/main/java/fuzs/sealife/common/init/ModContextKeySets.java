package fuzs.sealife.common.init;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.context.ContextKeySet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

public class ModContextKeySets {
    public static final Holder.Reference<ContextKeySet> TREASURE_ITEM_LOOT_CONTEXT_PARAM_SET = ModRegistry.REGISTRIES.register(
            Registries.CONTEXT_KEY_SET,
            "treasure_item",
            () -> new ContextKeySet.Builder().required(LootContextParams.ORIGIN)
                    .required(LootContextParams.TOOL)
                    .optional(LootContextParams.THIS_ENTITY)
                    .build());

    public static void bootstrap() {
        // NO-OP
    }
}
