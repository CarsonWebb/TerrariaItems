package me.carson.terrariaItems.weaponsFolder.weapons.bowFolder.bows;

import me.carson.terrariaItems.projectilesFolder.projectiles.HellwingBat;
import me.carson.terrariaItems.projectilesFolder.projectiles.PulseBolt;
import me.carson.terrariaItems.weaponsFolder.weapons.bowFolder.Bow;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class HellwingBow extends Bow implements Listener {

    private final HellwingBat hellwingBat = new HellwingBat(plugin);

    public HellwingBow(Plugin plugin) {
        super(plugin,"hellwing_bow.name","#FFC896", Material.MAGMA_CREAM,"hellwing_bow","HellwingBow",0,2f,6,0.25f, "hellwing_bow.lore");
    }

    public static ItemStack getItem(Plugin plugin) {
        return new HellwingBow(plugin).createItem();
    }

    @Override
    public void leftActivate(Player player) {

    }

    @Override
    public void rightActivate(Player player) {
        if (player.getInventory().contains(Material.ARROW)) {
            player.getInventory().removeItem(new ItemStack(Material.ARROW, 1));
            Location loc = player.getEyeLocation();
            hellwingBat.createProjectile(player,speed,damage,spread,100f);
            player.getWorld().playSound(loc, "terraria:repeater_use", 0.75F, 1.0F);
        }
    }

}
