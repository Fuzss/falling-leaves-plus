package fuzs.fallingleavesplus.common.client;

import fuzs.fallingleavesplus.common.client.particle.AbstractFallingLeavesParticleProvider;
import fuzs.fallingleavesplus.common.client.particle.TerrainFallingLeavesParticle;
import fuzs.fallingleavesplus.common.client.particle.settings.FallingLeavesManager;
import fuzs.fallingleavesplus.common.init.ModRegistry;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.core.v1.context.BuiltInClientContentContext;
import fuzs.puzzleslib.common.api.client.core.v1.context.ResourcePackReloadListenersContext;

public class FallingLeavesPlusClient implements ClientModConstructor {

    @Override
    public void onRegisterBuiltInClientContent(BuiltInClientContentContext context) {
        context.registerParticleProvider(ModRegistry.TERRAIN_LEAVES_PARTICLE_TYPE,
                new TerrainFallingLeavesParticle.Provider());
        context.registerParticleProvider(ModRegistry.FALLING_LEAVES_PARTICLE_TYPE,
                new AbstractFallingLeavesParticleProvider.LeavesProvider());
        context.registerParticleProvider(ModRegistry.FALLING_SNOWFLAKE_PARTICLE_TYPE,
                AbstractFallingLeavesParticleProvider.SnowflakeProvider::new);
    }

    @Override
    public void onAddResourcePackReloadListeners(ResourcePackReloadListenersContext context) {
        FallingLeavesManager.onAddResourcePackReloadListeners(context::registerReloadListener);
    }
}
