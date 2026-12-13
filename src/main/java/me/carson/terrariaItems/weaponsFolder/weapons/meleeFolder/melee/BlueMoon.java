package me.carson.terrariaItems.weaponsFolder.weapons.meleeFolder.melee;

import me.carson.terrariaItems.projectilesFolder.projectiles.BlueMoonProjectile;
import me.carson.terrariaItems.projectilesFolder.projectiles.Leaf;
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

public class BlueMoon extends Sword {

    private final HashMap<UUID, Long> lastClickTime = new HashMap<>();
    private final BlueMoonProjectile blueMoonProjectile=new BlueMoonProjectile(plugin);

    public BlueMoon(Plugin plugin) {
        super(plugin,"blue_moon.name","#FFC896",Material.LAPIS_LAZULI,"blue_moon","BlueMoon",0,0,0,0,0,"blue_moon.lore");
    }

    public static ItemStack getItem(Plugin plugin) {
        ItemStack item=new BlueMoon(plugin).createItem();
        ItemMeta meta= item.getItemMeta();
        meta.addAttributeModifier(Attribute.ATTACK_DAMAGE,new AttributeModifier(new NamespacedKey(plugin,"attack"),6, AttributeModifier.Operation.ADD_NUMBER, EquipmentSlotGroup.MAINHAND));
        item.setItemMeta(meta);
        return item;
    }

    @Override
    public void leftActivate(Player player) {
        if(blueMoonProjectile.moonExists(player)){return;}
        long currentTime = System.currentTimeMillis();
        long lastTime = lastClickTime.getOrDefault(player.getUniqueId(), 0L);

        if (currentTime - lastTime < 500) {
            return;
        }

        lastClickTime.put(player.getUniqueId(), currentTime);
        player.getWorld().playSound(player.getLocation(), "terraria:sword_use", 1.0F, 1.0F);
        blueMoonProjectile.createBlueMoon(player);
    }

    @Override
    public void rightActivate(Player player) {
        leftActivate(player);
    }
}
