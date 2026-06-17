package org.multicoder.keepish_inventory;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(Keepish_inventory.MODID)
public class Keepish_inventory {
    public static final String MODID = "keepish_inventory";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Keepish_inventory(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.SERVER, Config.SPEC);
    }

}
