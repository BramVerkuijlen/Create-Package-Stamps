package com.bramv.package_stamps.logic;

import com.simibubi.create.content.logistics.box.PackageItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;

public class PackageContentDetector {
    public static ItemStackHandler getPackageContents(ItemStack packageStack) {
        if (!PackageItem.isPackage(packageStack)) {
            return new ItemStackHandler(0);
        }

        return PackageItem.getContents(packageStack);
    }
}
