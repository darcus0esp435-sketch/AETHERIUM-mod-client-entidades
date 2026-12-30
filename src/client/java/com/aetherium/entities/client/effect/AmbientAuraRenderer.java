package com.aetherium.entities.client.effect;

import com.aetherium.entities.client.render.CreatureVisualProfile;
import com.aetherium.entities.client.util.CreatureTags;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;

public final class AmbientAuraRenderer {
    private AmbientAuraRenderer() {}

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.level == null || client.player == null || client.isPaused()) return;
            ClientLevel world = client.level;
            RandomSource random = RandomSource.create();
            for (Entity entity : world.entitiesForRendering()) {
                if (entity.distanceToSqr(client.player) > 32 * 32) continue;
                CreatureTags.shortId(entity).flatMap(CreatureVisualProfile::find).ifPresent(profile -> {
                    if (random.nextFloat() > profile.particleChance()) return;
                    double x = entity.getX() + (random.nextDouble() - 0.5) * entity.getBbWidth();
                    double y = entity.getY() + random.nextDouble() * entity.getBbHeight();
                    double z = entity.getZ() + (random.nextDouble() - 0.5) * entity.getBbWidth();
                    world.addParticle(profile.ambientParticle(), x, y, z, 0.0, 0.015, 0.0);
                });
            }
        });
    }
}
