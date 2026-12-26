package me.carson.terrariaItems.armorFolder.armors.forbiddenArmor;

import me.carson.terrariaItems.armorFolder.Armor;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.List;

public class ForbiddenRobes extends Armor {

    public ForbiddenRobes(Plugin plugin){
        super(plugin,"forbidden_robes.name","#FF96FF", Material.NETHERITE_CHESTPLATE,"forbidden_robes","forbidden_armor",EquipmentSlot.CHEST,"ForbiddenRobes","forbidden_robes.lore","forbidden_armor");
    }

    public static ItemStack getItem(Plugin plugin) {
        ItemStack item=new ForbiddenRobes(plugin).createItem();
        ItemMeta meta=item.getItemMeta();
        meta.addEnchant(Enchantment.PROTECTION,2,false);
        meta.setEnchantmentGlintOverride(false);
        item.setItemMeta(meta);
        return item;
    }

    @Override
    public void activateArmorEffect(Player player) {
        playerInstance.addExtraMana(player.getUniqueId(),40);
        playerInstance.addMaxStealth(player.getUniqueId(),40);
    }

    @Override
    public void deactivateArmorEffect(Player player) {
        playerInstance.subtractExtraMana(player.getUniqueId(),40);
        playerInstance.subtractMaxStealth(player.getUniqueId(),40);
    }
}
