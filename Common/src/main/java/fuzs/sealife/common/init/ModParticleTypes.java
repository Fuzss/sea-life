package fuzs.sealife.common.init;

import net.minecraft.core.Holder;
import net.minecraft.core.particles.SimpleParticleType;

public class ModParticleTypes {
    public static final Holder.Reference<SimpleParticleType> BUBBLE = ModRegistry.REGISTRIES.registerParticleType(
            "bubble");

    public static void bootstrap() {
        // NO-OP
    }
}
