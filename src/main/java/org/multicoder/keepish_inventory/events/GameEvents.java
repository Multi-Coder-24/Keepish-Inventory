package org.multicoder.keepish_inventory.events;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import org.multicoder.keepish_inventory.Config;
import org.multicoder.keepish_inventory.Keepish_inventory;

import java.util.stream.Collectors;

@EventBusSubscriber(modid = Keepish_inventory.MODID)
public class GameEvents {

    @SubscribeEvent
    public static void EntityRespawn(LivingDeathEvent event){
        if(event.getEntity() instanceof Player player){
            RandomSource rand = player.level().getRandom();
            player.getInventory().items.forEach(stack ->{
                if(stack.is(ItemTags.AXES) || stack.is(ItemTags.PICKAXES) || stack.is(ItemTags.SWORDS) || stack.is(ItemTags.SHOVELS) || stack.is(ItemTags.HOES)){
                    ApplyEnchantBasedDrops(stack,rand,player);
                    return;
                }
                if(Config.COMMON_ITEMS.get().stream().map(itemName -> BuiltInRegistries.ITEM.get(Identifier.parse(itemName))).collect(Collectors.toSet()).contains(stack.getItem()) || Config.UNCOMMON_ITEMS.get().stream().map(itemName -> BuiltInRegistries.ITEM.get(Identifier.parse(itemName))).collect(Collectors.toSet()).contains(stack.getItem()) || Config.RARE_ITEMS.get().stream().map(itemName -> BuiltInRegistries.ITEM.get(Identifier.parse(itemName))).collect(Collectors.toSet()).contains(stack.getItem()) || Config.VALUABLES_ITEMS.get().stream().map(itemName -> BuiltInRegistries.ITEM.get(Identifier.parse(itemName))).collect(Collectors.toSet()).contains(stack.getItem())){
                    ApplyOverrideBasedDrops(stack,rand,player);
                    return;
                }
                Rarity rarity = stack.getRarity();
                switch (rarity){
                    case COMMON -> {
                        if(rand.nextFloat() >= ((float) Config.COMMON_PERCENT.get() / 100))
                        {
                            player.drop(stack,true);
                            player.getInventory().removeItem(stack);
                        }
                    }
                    case UNCOMMON -> {
                        if(rand.nextFloat() >= ((float) Config.UNCOMMON_PERCENT.get() / 100))
                        {
                            player.drop(stack,true);
                            player.getInventory().removeItem(stack);
                        }
                    }
                    case RARE -> {
                        if(rand.nextFloat() >= ((float) Config.RARE_PERCENT.get() / 100))
                        {
                            player.drop(stack,true);
                            player.getInventory().removeItem(stack);
                        }
                    }
                    case EPIC -> {
                        if(rand.nextFloat() >= ((float) Config.VALUABLES_PERCENT.get() / 100))
                        {
                            player.drop(stack,true);
                            player.getInventory().removeItem(stack);
                        }
                    }
                }
            });
            ItemStack stack = player.getInventory().equipment.get(EquipmentSlot.FEET);
            ApplyEnchantBasedDrops(stack,rand,player);
            stack = player.getInventory().equipment.get(EquipmentSlot.LEGS);
            ApplyEnchantBasedDrops(stack,rand,player);
            stack = player.getInventory().equipment.get(EquipmentSlot.CHEST);
            ApplyEnchantBasedDrops(stack,rand,player);
            stack = player.getInventory().equipment.get(EquipmentSlot.HEAD);
            ApplyEnchantBasedDrops(stack,rand,player);
            event.setCanceled(true);
        }
    }
    public static void ApplyOverrideBasedDrops(ItemStack stack,RandomSource random,Player player){
        float Percent = 0.0f;
        if(Config.COMMON_ITEMS.get().stream().map(itemName -> BuiltInRegistries.ITEM.get(Identifier.parse(itemName))).collect(Collectors.toSet()).contains(stack.getItem())){
            Percent = ((float) Config.COMMON_PERCENT.get() / 100);
        }
        if(Config.UNCOMMON_ITEMS.get().stream().map(itemName -> BuiltInRegistries.ITEM.get(Identifier.parse(itemName))).collect(Collectors.toSet()).contains(stack.getItem())){
            Percent = ((float) Config.UNCOMMON_PERCENT.get() / 100);
        }
        if(Config.RARE_ITEMS.get().stream().map(itemName -> BuiltInRegistries.ITEM.get(Identifier.parse(itemName))).collect(Collectors.toSet()).contains(stack.getItem())){
            Percent = ((float) Config.RARE_PERCENT.get() / 100);
        }
        if(Config.VALUABLES_ITEMS.get().stream().map(itemName -> BuiltInRegistries.ITEM.get(Identifier.parse(itemName))).collect(Collectors.toSet()).contains(stack.getItem())){
            Percent = ((float) Config.VALUABLES_PERCENT.get() / 100);
        }
        if(random.nextFloat() >= Percent){
            player.drop(stack,true);
            player.getInventory().removeItem(stack);
        }
    }

    public static void ApplyEnchantBasedDrops(ItemStack stack,RandomSource random,Player player){
        int Enchantments = stack.getOrDefault(DataComponents.ENCHANTMENTS,ItemEnchantments.EMPTY).size();
        float Percent;
        if(Enchantments == 0){
            Percent = ((float) Config.VALUABLES_PERCENT.get() / 100);
        }else {
            Percent = ((float) Math.min(Config.VALUABLES_PERCENT.get() * Enchantments,100) / 100);
        }
        if(random.nextFloat() >= Percent){
            player.drop(stack,true);
            player.getInventory().removeItem(stack);
        }
    }

    @SubscribeEvent
    public static void PlayerClone(PlayerEvent.Clone event){
        Player oldPlayer = event.getOriginal();
        Player newPlayer = event.getEntity();
        oldPlayer.getInventory().items.forEach(newPlayer::addItem);
        newPlayer.getInventory().equipment.setAll(oldPlayer.getInventory().equipment);
    }
}
