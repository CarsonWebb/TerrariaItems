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

public class UmbraphileBoots extends Armor {

    public UmbraphileBoots(Plugin plugin){
        super(plugin,"umbraphile_boots.name","#96FF0A", Material.NETHERITE_BOOTS,"umbraphile_boots","umbraphile_armor", EquipmentSlot.FEET,"UmbraphileBoots","umbraphile_boots.lore","umbraphile_armor");
    }

    @Override
    public void activateArmorEffect(Player player) {
        playerInstance.addMaxStealth(player.getUniqueId(),25);
        playerInstance.addBonusRogue(player.getUniqueId(),0.09);
        playerInstance.addCritChance(player.getUniqueId(),0.06);
        player.setWalkSpeed(player.getWalkSpeed()+0.04f);
    }

    @Override
    public void deactivateArmorEffect(Player player) {
        playerInstance.subtractMaxStealth(player.getUniqueId(),25);
        playerInstance.subtractBonusRogue(player.getUniqueId(),0.09);
        playerInstance.subtractCritChance(player.getUniqueId(),0.06);
        player.setWalkSpeed(Math.max(player.getWalkSpeed() - 0.04f, 0.2f));
    }

    public static ItemStack getItem(Plugin plugin) {
        ItemStack item=new UmbraphileBoots(plugin).createItem();
        ItemMeta meta=item.getItemMeta();
        meta.addAttributeModifier(Attribute.ARMOR,new AttributeModifier(new NamespacedKey(plugin,"umbraphile_boots_armor"),15.0, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.FEET));
        meta.addAttributeModifier(Attribute.ARMOR_TOUGHNESS,new AttributeModifier(new NamespacedKey(plugin,"umbraphile_boots_armor_toughness"),5.0, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.FEET));
        meta.addAttributeModifier(Attribute.KNOCKBACK_RESISTANCE,new AttributeModifier(new NamespacedKey(plugin,"umbraphile_boots_k_resistance"),1.0, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.FEET));
        meta.addEnchant(Enchantment.PROTECTION,5,true);
        meta.setEnchantmentGlintOverride(false);
        item.setItemMeta(meta);
        return item;
    }

}
