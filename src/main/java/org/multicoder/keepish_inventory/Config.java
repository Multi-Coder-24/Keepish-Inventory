package org.multicoder.keepish_inventory;

import java.util.List;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec.IntValue COMMON_PERCENT = BUILDER.comment("The percent chance that common items are kept.").defineInRange("common", 20,0,100);
    public static final ModConfigSpec.IntValue UNCOMMON_PERCENT = BUILDER.comment("The percent chance that uncommon items are kept").defineInRange("uncommon", 40,0,100);
    public static final ModConfigSpec.IntValue RARE_PERCENT = BUILDER.comment("The percent chance that rare items are kept.").defineInRange("rare", 60,0,100);
    public static final ModConfigSpec.IntValue VALUABLES_PERCENT = BUILDER.comment("The percent chance that epic items are kept.").defineInRange("epic", 80,0,100);
    public static final ModConfigSpec.ConfigValue<List<? extends String>> COMMON_ITEMS = BUILDER.comment("An override list of items to be added to common category instead of using the rarity tag").defineListAllowEmpty("common_items",List.of("minecraft:cobblestone","minecraft:deepslate","minecraft:dirt"),() -> "",Config::validateItemName);
    public static final ModConfigSpec.ConfigValue<List<? extends String>> UNCOMMON_ITEMS = BUILDER.comment("An override list of items to be added to uncommon category instead of using the rarity tag").defineListAllowEmpty("uncommon_items",List.of("minecraft:amethyst_shard","minecraft:coal","minecraft:charcoal"),() -> "",Config::validateItemName);
    public static final ModConfigSpec.ConfigValue<List<? extends String>> RARE_ITEMS = BUILDER.comment("An override list of items to be added to rare category instead of using the rarity tag").defineListAllowEmpty("rare_items",List.of("minecraft:raw_iron","minecraft:raw_gold","minecraft:lapis_lazuli","minecraft:raw_copper"),() -> "",Config::validateItemName);
    public static final ModConfigSpec.ConfigValue<List<? extends String>> VALUABLES_ITEMS = BUILDER.comment("An override list of items to be added to epic category instead of using the rarity tag").defineListAllowEmpty("epic_items",List.of("minecraft:diamond","minecraft:iron_ingot","minecraft:gold_ingot","minecraft:netherite_ingot","minecraft:redstone"),() -> "",Config::validateItemName);
    static final ModConfigSpec SPEC = BUILDER.build();

    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(Identifier.parse(itemName));
    }
}
