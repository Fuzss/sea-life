package fuzs.sealife.common.data.client;

import fuzs.puzzleslib.common.api.client.data.v3.particles.AbstractParticleProvider;
import net.minecraft.resources.Identifier;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.sealife.common.init.ModParticleTypes;

public class ModParticleProvider extends AbstractParticleProvider {

    public ModParticleProvider(DataProviderContext context) {
        super(context);
    }

    @Override
    public void addParticles() {
        this.add(ModParticleTypes.BUBBLE_PARTICLE_TYPE.value(), Identifier.withDefaultNamespace("bubble"), -1);
    }
}
