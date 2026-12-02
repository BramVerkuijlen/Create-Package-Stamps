package com.bramv.package_stamps;

import com.bramv.package_stamps.logic.PackageContentDetector;
import com.simibubi.create.content.logistics.box.PackageItem;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.items.ItemStackHandler;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = CreatePackageStamps.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = CreatePackageStamps.MODID, value = Dist.CLIENT)
public class CreatePackageStampsClient {
    public CreatePackageStampsClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        CreatePackageStamps.LOGGER.info("HELLO FROM CLIENT SETUP");
        CreatePackageStamps.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }

    @SubscribeEvent
    static void onItemTooltip(ItemTooltipEvent event) {
        if (!PackageItem.isPackage(event.getItemStack())) {
            return;
        }

        ItemStackHandler contents =
                PackageContentDetector.getPackageContents(event.getItemStack());

        for (int i = 0; i < contents.getSlots(); i++) {
            ItemStack item = contents.getStackInSlot(i);

            if (!item.isEmpty()) {
                event.getToolTip().add(
                        Component.literal(item.getCount() + "x " + item.getHoverName().getString())
                );
            }
        }
    }
}
