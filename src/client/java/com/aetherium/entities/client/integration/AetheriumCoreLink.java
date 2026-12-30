package com.aetherium.entities.client.integration;

import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AetheriumCoreLink {
    private static final Logger LOGGER = LoggerFactory.getLogger("aetherium_entities");
    private AetheriumCoreLink() {}

    public static void connect() {
        if (FabricLoader.getInstance().isModLoaded("aetherium")) {
            LOGGER.info("AETHERIUM-CORE detectado; módulo de entidades activo de forma independiente.");
        } else {
            LOGGER.info("AETHERIUM-CORE no instalado; AETHERIUM-ENTIDADES funciona independiente.");
        }
    }
}
