package me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.melee;


import me.carson.terrariaItems.projectilesFolder.projectiles.SunfuryProjectile;
import me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.Sword;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlotGroup;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.Plugin;

import java.util.HashMap;
import java.util.UUID;

public class Sunfury extends Sword {

    private final HashMap<UUID, Long> lastClickTime = new HashMap<>();
    private final SunfuryProjectile sunfuryProjectile=new SunfuryProjectile(plugin);

    public Sunfury(Plugin plugin) {
        super(plugin,"sunfury.name","#FFC896",Material.FLINT,"sunfury","Sunfury",0,0,0,0,0,"sunfury.lore");
    }

    public static ItemStack getItem(Plugin plugin) {
        ItemStack item=new Sunfury(plugin).createItem();
        ItemMeta meta= item.getItemMeta();
        meta.addAttributeModifier(Attribute.ATTACK_DAMAGE,new AttributeModifier(new NamespacedKey(plugin,"attack"),9, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.MAINHAND));
        item.setItemMeta(meta);
        return item;
    }

    @Override
    public void leftActivate(Player player) {
        if(sunfuryProjectile.sunfuryExists(player)){return;}
        long currentTime = System.currentTimeMillis();
        long lastTime = lastClickTime.getOrDefault(player.getUniqueId(), 0L);

        if (currentTime - lastTime < 500) {
            return;
        }

        lastClickTime.put(player.getUniqueId(), currentTime);
        player.getWorld().playSound(player.getLocation(), "terraria:sword_use", 1.0F, 1.0F);
        sunfuryProjectile.createSunfury(player);
    }

    @Override
    public void rightActivate(Player player) {
        leftActivate(player);
    }
}
