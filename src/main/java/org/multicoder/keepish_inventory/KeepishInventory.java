package org.multicoder.keepish_inventory;

import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(KeepishInventory.MODID)
public class KeepishInventory {
    public static final String MODID = "keepish_inventory";
    public static final Logger LOGGER = LogUtils.getLogger();
    public KeepishInventory(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.SERVER,Config.SPEC);
    }
}
