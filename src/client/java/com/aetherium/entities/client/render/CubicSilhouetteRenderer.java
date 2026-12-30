package com.aetherium.entities.client.render;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The old buffer-based renderer targeted the pre-26.1 rendering pipeline.
 * Minecraft 26.4 uses LevelRenderEvents and RenderPass submissions instead.
 * Kept as an explicit registration point while the renderer is ported to
 * the 26.4 render-pass API; no legacy rendering classes are referenced here.
 */
public final class CubicSilhouetteRenderer {
    private static final Logger LOGGER = LoggerFactory.getLogger("aetherium_entities");

    private CubicSilhouetteRenderer() {}

    public static void register() {
        LOGGER.info("Cubic creature overlay is awaiting the Minecraft 26.4 render-pass port.");
    }
}
