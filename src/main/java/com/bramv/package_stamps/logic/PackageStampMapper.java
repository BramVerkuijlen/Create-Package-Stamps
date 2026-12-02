package com.bramv.package_stamps.logic;

import com.simibubi.create.content.logistics.box.PackageEntity;
import net.minecraft.resources.ResourceLocation;

public class PackageStampMapper {

    private static final ResourceLocation DEFAULT_STAMP =
            ResourceLocation.fromNamespaceAndPath(
                    "package_stamps",
                    "textures/stamps/test_stamp.png"
            );

    public static ResourceLocation getStampForPackage(
            PackageEntity packageEntity
    ) {
        return DEFAULT_STAMP;
    }
}