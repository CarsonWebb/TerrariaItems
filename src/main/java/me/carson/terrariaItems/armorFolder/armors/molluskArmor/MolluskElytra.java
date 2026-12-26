package me.carson.terrariaItems.armorFolder.armors.molluskArmor;

import me.carson.terrariaItems.armorFolder.Armor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

public class MolluskElytra extends Armor {

    public MolluskElytra(Plugin plugin){
        super(plugin,"mollusk_elytra.name","#FF96FF", Material.ELYTRA,"mollusk_elytra_sprite","mollusk_elytra_armor", EquipmentSlot.CHEST,"MolluskElytra","mollusk_elytra.lore","mollusk_armor");
    }

    public static ItemStack getItem(Plugin plugin) {
        ItemStack item=new MolluskElytra(plugin).createItem();
        ItemMeta meta=item.getItemMeta();
        meta.addAttributeModifier(Attribute.ARMOR,new AttributeModifier(new NamespacedKey(plugin,"mollusk_elytra_armor"),4.0, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.CHEST));
        item.setItemMeta(meta);
        return item;
    }

    @Override
    public void activateArmorEffect(Player player) {
        playerInstance.addBonusDamage(player.getUniqueId(),0.06);
        playerInstance.addCritChance(player.getUniqueId(),0.05);
        playerInstance.addDamageReduction(player.getUniqueId(),0.03);
        player.getAttribute(Attribute.WATER_MOVEMENT_EFFICIENCY).removeModifier(new AttributeModifier(new NamespacedKey(plugin,"mollusk_elytra_water_speed"),0.25, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        player.getAttribute(Attribute.WATER_MOVEMENT_EFFICIENCY).addModifier(new AttributeModifier(new NamespacedKey(plugin,"mollusk_elytra_water_speed"),0.25, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        player.setWalkSpeed(player.getWalkSpeed()-0.01f);
    }

    @Override
    public void deactivateArmorEffect(Player player) {
        playerInstance.subtractBonusDamage(player.getUniqueId(),0.06);
        playerInstance.subtractCritChance(player.getUniqueId(),0.05);
        playerInstance.subtractDamageReduction(player.getUniqueId(),0.03);
        player.getAttribute(Attribute.WATER_MOVEMENT_EFFICIENCY).removeModifier(new AttributeModifier(new NamespacedKey(plugin,"mollusk_elytra_water_speed"),0.25, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.ANY));
        player.setWalkSpeed(Math.min(player.getWalkSpeed() + 0.01f, 0.2f));
    }

}
