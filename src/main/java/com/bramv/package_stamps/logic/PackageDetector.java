package com.bramv.package_stamps.logic;

import com.simibubi.create.content.logistics.box.PackageEntity;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class PackageDetector {

    public static List<PackageEntity> findNearbyPackages(
            ClientLevel level,
            Vec3 position
    ) {
        //TODO Add config for stamp render distance, make default the entity render distance
        AABB searchArea = new AABB(position, position).inflate(32);

        return level.getEntitiesOfClass(
                PackageEntity.class,
                searchArea
        );
    }
}