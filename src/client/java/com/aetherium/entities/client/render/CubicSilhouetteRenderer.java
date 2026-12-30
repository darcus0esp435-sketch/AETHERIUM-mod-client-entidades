package com.aetherium.entities.client.render;

import com.aetherium.entities.client.util.CreatureTags;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class CubicSilhouetteRenderer {
    private CubicSilhouetteRenderer() {}

    public static void register() {
        WorldRenderEvents.AFTER_ENTITIES.register(CubicSilhouetteRenderer::afterEntities);
    }

    private static void afterEntities(WorldRenderContext ctx) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null || ctx.consumers() == null || ctx.matrixStack() == null) return;
        MultiBufferSource consumers = ctx.consumers();
        PoseStack pose = ctx.matrixStack();
        float partial = ctx.tickCounter().getGameTimeDeltaPartialTick(false);
        Vec3 camera = ctx.camera().getPosition();

        for (Entity entity : mc.level.entitiesForRendering()) {
            var profileOpt = CreatureTags.shortId(entity).flatMap(CreatureVisualProfile::find);
            if (profileOpt.isEmpty() || entity.distanceToSqr(mc.player) > 48 * 48) continue;
            CreatureVisualProfile profile = profileOpt.get();
            double x = Mth.lerp(partial, entity.xo, entity.getX()) - camera.x;
            double y = Mth.lerp(partial, entity.yo, entity.getY()) - camera.y;
            double z = Mth.lerp(partial, entity.zo, entity.getZ()) - camera.z;

            pose.pushPose();
            pose.translate(x, y, z);
            float yaw = Mth.lerp(partial, entity.yRotO, entity.getYRot());
            pose.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-yaw));
            pose.scale(profile.scaleHint(), profile.scaleHint(), profile.scaleHint());

            int color = profile.nameColor();
            float r = ((color >> 16) & 255) / 255f;
            float g = ((color >> 8) & 255) / 255f;
            float b = (color & 255) / 255f;
            drawBox(pose, consumers, -0.34f, 0.05f, -0.24f, 0.34f, 0.92f, 0.24f, r, g, b, 0.72f);
            drawBox(pose, consumers, -0.22f, 0.92f, -0.22f, 0.22f, 1.32f, 0.22f, r, g, b, 0.9f);

            switch (profile.style()) {
                case WINGS -> {
                    drawBox(pose, consumers, -0.95f, 0.35f, -0.05f, -0.34f, 1.05f, 0.05f, r, g, b, 0.7f);
                    drawBox(pose, consumers, 0.34f, 0.35f, -0.05f, 0.95f, 1.05f, 0.05f, r, g, b, 0.7f);
                }
                case ORBIT -> {
                    float angle = (entity.tickCount + partial) * 0.12f;
                    for (int i = 0; i < 3; i++) {
                        float a = angle + i * 2.094f;
                        float ox = Mth.cos(a) * 0.7f, oz = Mth.sin(a) * 0.7f;
                        drawBox(pose, consumers, ox - .07f, .6f, oz - .07f, ox + .07f, .74f, oz + .07f, .6f, .85f, 1f, .85f);
                    }
                }
                case TRAIL -> drawBox(pose, consumers, -.12f, .18f, .2f, .12f, .42f, .8f, r, g, b, .5f);
                case EMBER, ASH -> drawBox(pose, consumers, -.38f, 0f, -.28f, .38f, .18f, .28f, 1f, .32f, .08f, .65f);
                case RUNES -> drawBox(pose, consumers, -.52f, 0f, -.52f, .52f, .07f, .52f, r, g, b, .45f);
                default -> { }
            }
            pose.popPose();
        }
    }

    private static void drawBox(PoseStack pose, MultiBufferSource buffers,
            float x0, float y0, float z0, float x1, float y1, float z1,
            float r, float g, float b, float a) {
        Matrix4f matrix = pose.last().pose();
        VertexConsumer vc = buffers.getBuffer(RenderType.debugFilledBox());
        quad(vc, matrix, x0,y0,z0, x1,y0,z0, x1,y1,z0, x0,y1,z0, r,g,b,a);
        quad(vc, matrix, x0,y0,z1, x0,y1,z1, x1,y1,z1, x1,y0,z1, r,g,b,a);
        quad(vc, matrix, x0,y0,z0, x0,y0,z1, x1,y0,z1, x1,y0,z0, r,g,b,a);
        quad(vc, matrix, x0,y1,z0, x1,y1,z0, x1,y1,z1, x0,y1,z1, r,g,b,a);
        quad(vc, matrix, x0,y0,z0, x0,y1,z0, x0,y1,z1, x0,y0,z1, r,g,b,a);
        quad(vc, matrix, x1,y0,z0, x1,y0,z1, x1,y1,z1, x1,y1,z0, r,g,b,a);
    }

    private static void quad(VertexConsumer vc, Matrix4f m,
            float x0,float y0,float z0, float x1,float y1,float z1,
            float x2,float y2,float z2, float x3,float y3,float z3,
            float r,float g,float b,float a) {
        vc.addVertex(m,x0,y0,z0).setColor(r,g,b,a);
        vc.addVertex(m,x1,y1,z1).setColor(r,g,b,a);
        vc.addVertex(m,x2,y2,z2).setColor(r,g,b,a);
        vc.addVertex(m,x3,y3,z3).setColor(r,g,b,a);
    }
}
