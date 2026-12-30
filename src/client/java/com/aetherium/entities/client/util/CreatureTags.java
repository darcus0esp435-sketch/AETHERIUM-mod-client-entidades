package com.aetherium.entities.client.util;

import net.minecraft.world.entity.Entity;
import java.util.Optional;

/**
 * Entity scoreboard tags are not exposed on the client in this game version.
 * Until the Paper plugin sends creature IDs through a clientbound payload,
 * resolve the currently supported prototypes by their visible custom names.
 */
public final class CreatureTags {
    private CreatureTags() {}

    public static boolean isAetherium(Entity entity) {
        return shortId(entity).isPresent();
    }

    public static Optional<String> shortId(Entity entity) {
        if (entity.getCustomName() == null) return Optional.empty();
        String name = entity.getCustomName().getString();
        return switch (name) {
            case "Zafiriel" -> Optional.of("zafiriel");
            case "Guardián de Mármol" -> Optional.of("guardian_de_marmol");
            case "Wyvern de Ceniza" -> Optional.of("wyvern_de_ceniza");
            default -> Optional.empty();
        };
    }
}
