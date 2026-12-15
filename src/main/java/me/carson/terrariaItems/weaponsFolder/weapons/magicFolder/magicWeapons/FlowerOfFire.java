package me.carson.terrariaItems.weaponsFolder.weapons.magicFolder.magicWeapons;

import me.carson.terrariaItems.projectilesFolder.projectiles.AmethystBolt;
import me.carson.terrariaItems.projectilesFolder.projectiles.BallOfFire;
import me.carson.terrariaItems.weaponsFolder.weapons.magicFolder.Magic;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

public class FlowerOfFire extends Magic {

    private final BallOfFire ballOfFire = new BallOfFire(plugin);

    public FlowerOfFire(Plugin plugin) {
        super(plugin,"flower_of_fire.name","#FFC896", Material.BLAZE_ROD,"flower_of_fire","FlowerOfFire",5,0.75f,5,0,200,9,"flower_of_fire.lore");
    }

    @Override
    public void rightActivate(Player player) {
        if(manaManagerInstance.useMana(player,cost)){
            ballOfFire.createBall(player,speed,duration);
            player.getWorld().playSound(player.getLocation(), "terraria:flame", 0.75F, 1.0F);
        }
    }

    public static ItemStack getItem(Plugin plugin) {
        return new FlowerOfFire(plugin).createItem();
    }

}
