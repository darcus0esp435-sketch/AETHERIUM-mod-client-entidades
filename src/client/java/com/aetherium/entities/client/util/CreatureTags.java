package com.aetherium.entities.client.util;

import net.minecraft.world.entity.Entity;
import java.util.Optional;

public final class CreatureTags {
    public static final String ROOT = "aetherium_creature";
    public static final String PREFIX = "aetherium_creature:";

    private CreatureTags() {}

    public static boolean isAetherium(Entity entity) {
        if (entity.getTags().contains(ROOT)) return true;
        return shortId(entity).isPresent();
    }

    public static Optional<String> shortId(Entity entity) {
        for (String tag : entity.getTags()) {
            if (tag.startsWith(PREFIX)) return Optional.of(tag.substring(PREFIX.length()));
        }
        // Fallback for the current Paper prototype: custom names are synced,
        // unlike PersistentDataContainer values. Scoreboard tags remain preferred.
        if (entity.getCustomName() != null) {
            String name = entity.getCustomName().getString();
            return switch (name) {
                case "Zafiriel" -> Optional.of("zafiriel");
                case "Guardián de Mármol" -> Optional.of("guardian_de_marmol");
                case "Wyvern de Ceniza" -> Optional.of("wyvern_de_ceniza");
                default -> Optional.empty();
            };
        }
        return Optional.empty();
    }
}
