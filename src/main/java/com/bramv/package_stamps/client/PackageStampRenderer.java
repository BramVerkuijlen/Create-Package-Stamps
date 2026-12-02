package com.bramv.package_stamps.client;

import com.bramv.package_stamps.logic.PackageStampMapper;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import com.simibubi.create.content.logistics.box.PackageEntity;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

public class PackageStampRenderer {

    public static void renderStamp(
            PackageEntity packageEntity,
            RenderLevelStageEvent event
    ) {
        PoseStack poseStack = event.getPoseStack();
        var camera = event.getCamera().getPosition();

        poseStack.pushPose();

        poseStack.translate(
                packageEntity.getX() - camera.x,
                packageEntity.getY() + 1.5 - camera.y,
                packageEntity.getZ() - camera.z
        );

        float size = 0.25f;

        ResourceLocation stampTexture =
                PackageStampMapper.getStampForPackage(packageEntity);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(true);
        RenderSystem.disableCull();

        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture(0, stampTexture);

        BufferBuilder buffer = Tesselator.getInstance().begin(
                VertexFormat.Mode.QUADS,
                DefaultVertexFormat.POSITION_TEX
        );

        var matrix = poseStack.last().pose();

        buffer.addVertex(matrix, -size, 0, -size).setUv(0, 0);
        buffer.addVertex(matrix, -size, 0, size).setUv(0, 1);
        buffer.addVertex(matrix, size, 0, size).setUv(1, 1);
        buffer.addVertex(matrix, size, 0, -size).setUv(1, 0);

        BufferUploader.drawWithShader(buffer.buildOrThrow());

        RenderSystem.enableCull();
        RenderSystem.disableBlend();

        poseStack.popPose();
    }
}