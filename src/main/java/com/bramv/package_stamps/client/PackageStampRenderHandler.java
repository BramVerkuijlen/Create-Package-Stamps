package com.bramv.package_stamps.client;

import com.bramv.package_stamps.CreatePackageStamps;
import com.bramv.package_stamps.logic.PackageDetector;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

@EventBusSubscriber(
        modid = CreatePackageStamps.MODID,
        value = Dist.CLIENT
)
public class PackageStampRenderHandler {

    @SubscribeEvent
    public static void onRenderLevelStage(RenderLevelStageEvent event) {

        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_ENTITIES) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();

        if (minecraft.level == null) {
            return;
        }

        var packages = PackageDetector.findNearbyPackages(
                minecraft.level,
                event.getCamera().getPosition()
        );

        for (var packageEntity : packages) {
            PackageStampRenderer.renderStamp(packageEntity, event);
        }
    }
}