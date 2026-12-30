package com.aetherium.entities.client.render;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.Identifier;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Client-side visual metadata. Texture identifiers are kept ready for the
 * dedicated 26.4 renderer implementation.
 */
public record CreatureVisualProfile(
        String shortId, int nameColor, ParticleOptions ambientParticle,
        float particleChance, float scaleHint, Style style, Identifier texture
) {
    public enum Style { WINGS, ORBIT, TRAIL, EMBER, ASH, RUNES, DUST_FALL, SPARK }
    private static final Map<String, CreatureVisualProfile> BY_ID = new HashMap<>();

    static {
        reg("zafiriel", 0x9BCBFF, ParticleTypes.GLOW, 0.12f, 0.65f, Style.SPARK);
        reg("guardian_de_marmol", 0xD0D8E0, ParticleTypes.END_ROD, 0.18f, 1.8f, Style.RUNES);
        reg("wyvern_de_ceniza", 0xA05030, ParticleTypes.SMOKE, 0.16f, 1.45f, Style.ASH);
    }

    private static void reg(String id, int color, ParticleOptions particle, float chance, float scale, Style style) {
        BY_ID.put(id, new CreatureVisualProfile(id, color, particle, chance, scale, style,
                Identifier.fromNamespaceAndPath("aetherium", "textures/entity/" + id + ".png")));
    }

    public static Optional<CreatureVisualProfile> find(String id) {
        return Optional.ofNullable(BY_ID.get(id));
    }
}
