package me.carson.terrariaItems.armorFolder.armors.umbraphileArmor;

import me.carson.terrariaItems.armorFolder.Armor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

public class UmbraphileElytra extends Armor {

    public UmbraphileElytra(Plugin plugin){
        super(plugin,"umbraphile_elytra.name","#96FF0A", Material.ELYTRA,"umbraphile_elytra_sprite","umbraphile_elytra_armor", EquipmentSlot.CHEST,"UmbraphileElytra","umbraphile_elytra.lore","umbraphile_armor");
    }

    public static ItemStack getItem(Plugin plugin) {
        ItemStack item=new UmbraphileElytra(plugin).createItem();
        ItemMeta meta=item.getItemMeta();
        meta.addAttributeModifier(Attribute.ARMOR,new AttributeModifier(new NamespacedKey(plugin,"umbraphile_elytra_armor"),10.0, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.CHEST));
        meta.addEnchant(Enchantment.PROTECTION,3,true);
        meta.setEnchantmentGlintOverride(false);
        item.setItemMeta(meta);
        return item;
    }

    @Override
    public void activateArmorEffect(Player player) {
        playerInstance.addMaxStealth(player.getUniqueId(),30);
        playerInstance.addBonusRogue(player.getUniqueId(),0.1);
        playerInstance.addCritChance(player.getUniqueId(),0.1);
    }

    @Override
    public void deactivateArmorEffect(Player player) {
        playerInstance.subtractMaxStealth(player.getUniqueId(),30);
        playerInstance.subtractBonusRogue(player.getUniqueId(),0.1);
        playerInstance.subtractCritChance(player.getUniqueId(),0.1);
    }

}
