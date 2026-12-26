package me.carson.terrariaItems.armorFolder.armors.ArmoredSkeletonArmor;

import me.carson.terrariaItems.armorFolder.Armor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class ArmoredSkeletonChestplate extends Armor {

    public ArmoredSkeletonChestplate(Plugin plugin){
        super(plugin,"unobtainable.name","#FFFFFF", Material.NETHERITE_CHESTPLATE,"cactus_chestplate","armored_skeleton_armor", EquipmentSlot.CHEST,"ArmoredSkeletonChestplate","unobtainable.lore","unobtainable");
    }

    @Override
    public void activateArmorEffect(Player player) {
    }

    @Override
    public void deactivateArmorEffect(Player player) {
    }

    public static ItemStack getItem(Plugin plugin) {
        return new ArmoredSkeletonChestplate(plugin).createItem();
    }

}
