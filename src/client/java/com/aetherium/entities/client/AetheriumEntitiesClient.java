package com.aetherium.entities.client;

import com.aetherium.entities.client.effect.AmbientAuraRenderer;
import com.aetherium.entities.client.integration.AetheriumCoreLink;
import com.aetherium.entities.client.render.CubicSilhouetteRenderer;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AetheriumEntitiesClient implements ClientModInitializer {
    public static final String MOD_ID = "aetherium_entities";
    private static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        CubicSilhouetteRenderer.register();
        AmbientAuraRenderer.register();
        AetheriumCoreLink.connect();
        LOGGER.info("AETHERIUM-ENTIDADES client {} inicializado.", "0.8.0");
    }
}
