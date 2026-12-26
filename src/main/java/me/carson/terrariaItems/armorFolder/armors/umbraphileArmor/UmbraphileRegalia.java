package me.carson.terrariaItems.armorFolder.armors.umbraphileArmor;

import me.carson.terrariaItems.armorFolder.Armor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

import java.util.Set;

public class UmbraphileRegalia extends Armor implements Listener {



    public UmbraphileRegalia(Plugin plugin){
        super(plugin,"umbraphile_regalia.name","#96FF0A", Material.NETHERITE_CHESTPLATE,"umbraphile_regalia","umbraphile_armor", EquipmentSlot.CHEST,"UmbraphileRegalia","umbraphile_regalia.lore","umbraphile_armor");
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

    public static ItemStack getItem(Plugin plugin) {
        ItemStack item=new UmbraphileRegalia(plugin).createItem();
        ItemMeta meta=item.getItemMeta();
        meta.addAttributeModifier(Attribute.ARMOR,new AttributeModifier(new NamespacedKey(plugin,"umbraphile_regalia_armor"),25.0, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.CHEST));
        meta.addAttributeModifier(Attribute.ARMOR_TOUGHNESS,new AttributeModifier(new NamespacedKey(plugin,"umbraphile_regalia_armor_toughness"),5.0, AttributeModifier.Operation.ADD_NUMBER,EquipmentSlotGroup.CHEST));
        meta.addAttributeModifier(Attribute.KNOCKBACK_RESISTANCE,new AttributeModifier(new NamespacedKey(plugin,"umbraphile_regalia_k_resistance"),1.0, AttributeModifier.Operation.ADD_NUMBER,EquipmentSlotGroup.CHEST));
        meta.addEnchant(Enchantment.PROTECTION,5,true);
        meta.setEnchantmentGlintOverride(false);
        item.setItemMeta(meta);
        return item;
    }

}
