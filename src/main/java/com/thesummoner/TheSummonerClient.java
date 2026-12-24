package com.thesummoner;

import com.thesummoner.client.renderer.SalamanderRenderer;
import com.thesummoner.registry.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class TheSummonerClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        EntityRenderers.register(
                ClientRegistries.ENTITY_RENDERER,
                ModEntities.SALAMANDER,
                SalamanderRenderer::new
        );
        EntityRenderers.register(
                ClientRegistries.ENTITY_RENDERER,
                ModEntities.IMP_DEMON,
                SalamanderRenderer::new
        );
    }
}
