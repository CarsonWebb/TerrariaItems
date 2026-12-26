package me.carson.terrariaItems.armorFolder.armors.molluskArmor;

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

public class MolluskBoots extends Armor {

    public MolluskBoots(Plugin plugin){
        super(plugin,"mollusk_boots.name","#FF96FF", Material.NETHERITE_BOOTS,"mollusk_boots","mollusk_armor",EquipmentSlot.FEET,"MolluskBoots","mollusk_boots.lore","mollusk_armor");
    }

    public static ItemStack getItem(Plugin plugin) {
        ItemStack item=new MolluskBoots(plugin).createItem();
        ItemMeta meta=item.getItemMeta();
        meta.addAttributeModifier(Attribute.ARMOR,new AttributeModifier(new NamespacedKey(plugin,"mollusk_boots_armor"),5.0, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.FEET));
        meta.addEnchant(Enchantment.PROTECTION,2,false);
        meta.setEnchantmentGlintOverride(false);
        item.setItemMeta(meta);
        return item;
    }

    @Override
    public void activateArmorEffect(Player player) {
        playerInstance.addBonusDamage(player.getUniqueId(),0.05);
        playerInstance.addCritChance(player.getUniqueId(),0.04);
        playerInstance.addDamageReduction(player.getUniqueId(),0.03);
        player.getAttribute(Attribute.WATER_MOVEMENT_EFFICIENCY).removeModifier(new AttributeModifier(new NamespacedKey(plugin,"mollusk_boots_water_speed"),0.25, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        player.getAttribute(Attribute.WATER_MOVEMENT_EFFICIENCY).addModifier(new AttributeModifier(new NamespacedKey(plugin,"mollusk_boots_water_speed"),0.25, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        player.setWalkSpeed(player.getWalkSpeed()-0.01f);
    }

    @Override
    public void deactivateArmorEffect(Player player) {
        playerInstance.subtractBonusDamage(player.getUniqueId(),0.06);
        playerInstance.subtractCritChance(player.getUniqueId(),0.04);
        playerInstance.subtractDamageReduction(player.getUniqueId(),0.03);
        player.getAttribute(Attribute.WATER_MOVEMENT_EFFICIENCY).removeModifier(new AttributeModifier(new NamespacedKey(plugin,"mollusk_boots_water_speed"),0.25, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        player.setWalkSpeed(Math.min(player.getWalkSpeed() + 0.01f, 0.2f));
    }
}
